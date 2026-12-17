# 哈希表的存储原理与 HashMap 底层结构

本文基于 4 张哈希表与 `HashMap` 源码学习示意图整理而成，结合纯 ASCII 结构图、原图中文标注对照表、带注释的源码片段以及 JDK 21 源码核对说明，梳理哈希表的存储流程、桶数组与单向链表的组织方式，以及 `HashMap` 核心字段和 `Node` 内部类的实现细节。

## 哈希表的存储原理

下图还原了向 `HashMap` 中依次执行 `map.put("张三", "重庆")` 和 `map.put("李四", "成都")` 时，计算哈希值、取模定位数组索引、发生哈希冲突以及将键值对封装为 `Node` 对象存入桶数组和单向链表的完整过程。

```text
                                       Storage Principle of a Hash Table

map.put(K1, V1);                                                      +--------+
+------+                 +--------+                  +---+          0 |        |  Two cases when adding a key-value pair:
|  K1  |--hashCode()---->| 774889 |--hash % len----->| 9 |--+         +--------+  Case 1: If index 9 has no element yet,
+------+                 +--------+                  +---+  |       1 |        |          wrap the key-value pair into a
  key                    hash value                  index  |         +--------+          Node object and store it at index 9.
                                                            |       2 |        |
                                                            |         +--------+  Case 2: If index 9 already has an element
                                                            |       3 |        |          (the head node), traverse the
Two causes of hash collision:                               |         +--------+          entire singly linked list.
  Case 1: Different keys get the same hash value, so        |       4 |        |          - If a node's key equals the new
          the computed index is the same.                   |         +--------+            key, overwrite its value.
  Case 2: Different keys get different hash values,         |       5 |        |          - If all nodes' keys differ from
          but "hash % len" gives the same index.            |         +--------+            the new key, wrap the key-value
                                    store entry at index 9  |       6 |        |            pair into a Node object and
                                                            |         +--------+            insert it at the front of the
                                                            |       7 |        |            singly linked list.
                                                            |         +--------+
                                                            |       8 |        |
                                                            v         +--------+     +--------+------+------+------+     +--------+------+------+------+
                                                            +-----> 9 |    ----+---->| 842061 |  K2  |  V2  |  ----+---->| 774889 |  K1  |  V1  | null |
                                                            ^         +--------+     +--------+------+------+------+     +--------+------+------+------+
                                    store entry at index 9  |    .... |        |        hash    key   value   next          hash    key   value   next
map.put(K2, V2);                                            |         +--------+
+------+                 +--------+                  +---+  |      14 |        |
|  K2  |--hashCode()---->| 842061 |--hash % len----->| 9 |--+         +--------+
+------+                 +--------+  (*possible)     +---+         15 |        |
  key                    hash value                  index            +--------+
```

> 图例：中央竖排方框表示底层数组（默认长度 16，下标 `0`~`15`，原图中下标数字及 `9` 与 `14` 之间的省略号 `....` 为红字，表示省略下标 `10`~`13`）。左侧上下两条路径分别对应两次 `put` 调用，经过 `hashCode()` 与 `hash % len`（哈希值 % 数组长度）计算得到索引值 `9`，经上下箭头汇入下标 `9` 的数组槽位；下方箭头下的 `(*possible)` 在原图中为红字“可能”。下标 `9` 的槽位向右引出单向链表，连线穿过方框右边框时用 `+` 表示交点；每个 `Node` 节点由左至右包含 `hash`、`key`、`value`、`next` 四个字段。图中新插入的 `K2` 排在链表最前面、指向旧节点 `K1`，`K1` 的 `next` 为 `null`，按原图展示了头插法效果。

为保证等宽对齐，图中用 `K1`、`V1`、`K2`、`V2` 代替中文字符串，对应关系如下：

| 图中标记 | 对应语句 | 实际内容 | 对应哈希值 | 图中目标索引 |
| --- | --- | --- | --- | --- |
| `K1` | `map.put("张三", "重庆");` | `"张三"` | `774889` | `9` |
| `V1` | `map.put("张三", "重庆");` | `"重庆"` | — | `9` |
| `K2` | `map.put("李四", "成都");` | `"李四"` | `842061` | `9`（示意可能碰撞） |
| `V2` | `map.put("李四", "成都");` | `"成都"` | — | `9`（示意可能碰撞） |

图中英文标注与原图中文文本的完整对照如下：

| 位置 | 原图中文文本 |
| --- | --- |
| 顶部居中标题 | 哈希表的存储原理 |
| 流程箭头与方框下标 | `key` / `hashCode()` / `哈希值` / `哈希值%数组长度` / `索引值` |
| 下方 `hash % len` 箭头下方（红字） | 可能 |
| 上下两条通往索引 `9` 的箭头旁 | 把键值对存入到索引为9的位置 |
| 中左：哈希冲突说明 | 产生哈希冲突的两种情况<br>情况一：不同的key获得的哈希值相同，那么计算得到的索引位置就相同。<br>情况二：通过key得到不同的哈希值，但是通过“哈希值%数组长度”的结果相同。 |
| 右上：添加键值对说明 | 添加键值对的两种情况：<br>情况一：如果索引为9的位置没有存储元素，则将键值对封装为Node对象，然后存入到索引为9的位置中。<br>情况二：如果索引为9的位置有存储元素（首节点），那么就遍历整个单链表，如果遍历出来节点的key和添加键值对的key相同，则做覆盖操作；如果单链表遍历出来节点的key和添加键值对的key都不同，则把添加键值对封装为Node对象，最后插入到单链表最前面。 |

## HashMap 哈希表的图形表示

下图以横向数组 `Node[] table` 与纵向单向链表的视角，直观展示 `HashMap` 底层哈希表“数组 + 单向链表”的整体结构，以及每个 `Node` 对象的内部构成。

```text
HashMap represented graphically
Graphical representation of a hash table
                                                                       Node[ ] table
       0             1             2             3             4             5
+-------------+-------------+-------------+-------------+-------------+-------------+
|  +-------+  |  +-------+  |             |  +-------+  |  +-------+  |             |
|  | hash  |  |  | hash  |  |             |  | hash  |  |  | hash  |  |             |
|  +-------+  |  +-------+  |             |  +-------+  |  +-------+  |             |
|  | key   |  |  | key   |  |             |  | key   |  |  | key   |  |             |
|  +-------+  |  +-------+  |             |  +-------+  |  +-------+  |             |
|  | value |  |  | value |  |             |  | value |  |  | value |  |             |
|  +-------+  |  +-------+  |             |  +-------+  |  +-------+  |             |
|  | next  |  |  | next  |  |             |  | next  |  |  | next  |  |             |
|  +---+---+  |  +---+---+  |             |  +---+---+  |  +---+---+  |             |
+------+------+------+------+-------------+------+------+------+------+-------------+
       |             |                           |             |
       |             |                           |             |
   +---+---+     +---+---+                   +---+---+     +---+---+
   | hash  |     | hash  |                   | hash  |     | hash  |    key and value are actually stored together.
   +-------+     +-------+                   +-------+     +-------+    Underneath, key and value are encapsulated
   | key   |     | key   |                   | key   |     | key   |    inside a Node object.
   +-------+     +-------+                   +-------+     +-------+    Node implements the Map.Entry interface.
   | value |     | value |                   | value |     | value |    A Node object consists of 4 parts:
   +-------+     +-------+                   +-------+     +-------+      hash
   | next  |     | next  |                   | next  |     | next  |      key
   +---+---+     +-------+                   +-------+     +---+---+      value
       |                                                       |          next
       |                                                       |
   +---+---+                                               +---+---+
   | hash  |                                               | hash  |
   +-------+                                               +-------+
   | key   |     Hash table data structure:                | key   |
   +-------+       Relatively high lookup efficiency,      +-------+
   | value |       and relatively high random              | value |
   +-------+       insert/delete efficiency.               +-------+
   | null  |       A very excellent data structure.        | next  |
   +-------+                                               +-------+
```

> 图例：顶部横向 6 格数组表示 `Node[] table`（示意下标 `0`~`5`，标签 `Node[] table` 按原图位置标在下标 `5` 上方）。下标 `2`、`5` 为空槽位；下标 `0`、`4` 各串联 3 个 `Node` 节点，下标 `1`、`3` 各串联 2 个 `Node` 节点。每个节点内部自上而下依次为 `hash`、`key`、`value`、`next` 四个字段，竖线表示当前节点的 `next` 引用指向同一桶内的下一个 `Node` 节点（穿过数组下边框时用 `+` 表示交点）。按原图忠实还原：只有下标 `0` 链表的末尾节点把第 4 格明确写成了 `null`，下标 `1`、`3`、`4` 链表末尾节点的第 4 格仍写着字段名 `next`（实际运行期这些尾节点的 `next` 值同样为 `null`）。

图中英文说明与原图中文文本的对照如下：

| 位置 | 原图中文文本 |
| --- | --- |
| 左上角标题 | HashMap集合使用图形的方式表示出来。<br>哈希表的图形表示。 |
| 数组右上角 | `Node[ ] table` |
| 右侧文字说明 | key和value实际上是放在一起的。<br>key和value在底层是被封装到Node对象当中<br>Node对象实现了Map.Entry接口<br>Node对象包括四部分：<br>&emsp;hash<br>&emsp;key<br>&emsp;value<br>&emsp;next |
| 左下方文字说明 | 哈希表的数据结构：<br>&emsp;查询效率较高，随机增删效率较高。是一种非常优秀的数据结构 |

## HashMap 核心字段与 Node 源码解析

下面两段源码分别对应 `java.util.HashMap` 的核心实例字段与静态内部类 `Node<K, V>`（保留原截图中的英文 Javadoc，并补充中文注释与原图红框标注）。

### HashMap 核心字段

```java
// HashMap 继承自抽象骨架类 AbstractMap（完整源码同时实现了 Map<K, V>, Cloneable, Serializable）
public class HashMap<K, V> extends AbstractMap<K, V> {

    /**
     * The table, initialized on first use, and resized as necessary. When allocated,
     * length is always a power of two. (We also tolerate length zero in some operations
     * to allow bootstrapping mechanics that are currently not needed.)
     *
     * 【原图红框标注】核心数组，长度必须一直保持是 2 的整数幂。
     * - 延迟初始化：new HashMap<>() 时 table 仍为 null，首次 put 时才按默认容量 16 初始化。
     * - 长度保持 2 的整数幂：可将取模定位优化为位运算 (table.length - 1) & hash，
     *   且扩容（2 倍）时节点只需判断新增的一位比特，就能确定留在原下标还是偏移 oldCap。
     * - transient：不走 Java 默认序列化，改由 HashMap 自定义的 writeObject/readObject 序列化。
     */
    transient Node<K, V>[] table;

    /**
     * Holds cached entrySet(). Note that AbstractMap fields are used for keySet() and values().
     *
     * 缓存 entrySet() 返回的键值对集合视图；
     * keySet() 和 values() 对应的视图缓存字段定义在父类 AbstractMap 中。
     */
    transient Set<Map.Entry<K, V>> entrySet;

    /**
     * The number of key-value mappings contained in this map.
     *
     * 【原图红框标注】键值对个数。
     * 记录整个 HashMap 中实际存放的键值对总数（包含所有桶位及其链表/红黑树中的全部节点），
     * 注意它不是底层数组 table 的长度（容量）。
     */
    transient int size;

    // ... 其余常量、字段与方法省略
}
```

### 静态内部类 `Node<K, V>`

```java
/**
 * HashMap 底层用于封装单个键值对的节点类（单向链表节点）。
 * - static：静态内部类，不隐式持有外部 HashMap 实例的引用，减少内存开销。
 * - implements Map.Entry<K, V>：对外以标准键值对条目接口暴露 getKey() / getValue() / setValue()。
 */
static class Node<K, V> implements Map.Entry<K, V> {
    final int hash;      // 缓存 key 经 HashMap.hash(key) 扰动计算后的哈希值；final 保证节点创建后不可变
    final K key;         // 键对象引用；final 保证节点在桶中的键引用不会被篡改，避免定位失效
    V value;             // 值对象引用；可变，当相同 key 再次 put 或调用 setValue() 时会覆盖更新
    Node<K, V> next;     // 指向同一哈希桶中单向链表的下一个节点；尾节点的 next 为 null

    // 构造方法：将哈希值、键、值以及后继节点引用封装为一个 Node 对象
    Node(int hash, K key, V value, Node<K, V> next) {
        this.hash = hash;
        this.key = key;
        this.value = value;
        this.next = next;
    }

    // ... getKey() / getValue() / toString() / hashCode() / setValue() / equals() 等方法省略
}
```

## 与 JDK 21 源码对照与细节补充

上面两张示意图用于帮助直观理解哈希表的核心思想；对照本机 OpenJDK 21（`java.util.HashMap`）的实际实现，有几处关键细节值得特别留意：

1. **哈希扰动与下标计算**：图 1 用 `key.hashCode()` 和 `哈希值 % 数组长度` 来直观展示桶位定位。JDK 21 `HashMap` 源码实际会先通过 `hash(Object key)` 做一次高 16 位与低 16 位异或的扰动计算：
   ```java
   static final int hash(Object key) {
       int h;
       // null 键固定返回 0，因此 HashMap 允许最多一个 null 键；
       // 非 null 键将 hashCode 高 16 位参与低 16 位异或，降低数组较小时低位碰撞的概率。
       return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
   }
   ```
   定位数组索引时则使用 `(n - 1) & hash`（其中 `n = table.length`）。正是因为 `table` 的长度始终保持为 2 的整数幂（默认初始容量 `DEFAULT_INITIAL_CAPACITY = 16`），`n - 1` 的二进制低位全为 `1`，按位与操作不仅等价于非负整数对 `n` 取模，而且执行速度更快。
2. **图中 `"张三"` 与 `"李四"` 哈希值的实测核对**：按 Java `String.hashCode()` 的计算规则（UTF-16 编码逐字符乘 31 累加）：
   - `"张三".hashCode()` 确实等于 `774889`（`'张'` 为 `24352`，`'三'` 为 `19977`，`24352 * 31 + 19977 = 774889`），且按原图公式 `774889 % 16 = 9`。
   - `"李四".hashCode()` 确实等于 `842061`（`'李'` 为 `26446`，`'四'` 为 `22235`，`26446 * 31 + 22235 = 842061`），不过 `842061 % 16 = 13`，并不等于 `9`；这也是原图在 `"李四"` 的 `哈希值%数组长度` 箭头下方特意用红字标出“可能”的原因——用于示意不同哈希值在取模后可能落入同一个桶位。
   - 若按 JDK 21 实际的 `HashMap.hash(key)` 扰动后再按位与 `(16 - 1) & hash`，`"张三"` 的扰动值为 `774882`（落入索引 `2`），`"李四"` 的扰动值为 `842049`（落入索引 `1`）。
3. **头插法与尾插法（JDK 7 与 JDK 8+ 的演进）**：图 1 右上角文字和索引 `9` 处的链表结构展示了**头插法**（新节点 `"李四"` 插入到单链表最前面，位于旧节点 `"张三"` 之前），这对应 JDK 7 的 `HashMap` 实现。从 JDK 8 起（包含 JDK 21），`HashMap` 改为**尾插法**——遍历链表确认没有重复 `key` 后直接挂到链表末尾，避免多线程并发扩容时头插法可能引发的环形链表死循环问题。
4. **“数组 + 单向链表”与红黑树树化（JDK 8+）**：图 1 和图 2 展示的是哈希表最基础的“数组 + 单向链表”形态。在 JDK 8 及之后版本中，当某个桶的链表节点数超过阈值 `TREEIFY_THRESHOLD = 8`（即插入第 9 个节点触发判断）且数组长度达到 `MIN_TREEIFY_CAPACITY = 64` 时，该桶的链表会转为红黑树（内部类 `HashMap$TreeNode`，继承自 `LinkedHashMap$Entry` 而后者继承自 `HashMap$Node`），将单桶最坏查询时间复杂度从 $O(n)$ 降至 $O(\log n)$；如果此时数组长度还不到 64，则优先调用 `resize()` 扩容而非树化。扩容拆分后若树节点数降到 `UNTREEIFY_THRESHOLD = 6` 及以下，红黑树会退化回单向链表。
5. **键重复判定与 `hashCode()` / `equals()` 契约**：图 1“情况二”提到“遍历出来节点的 key 和添加键值对的 key 相同，则做覆盖操作”。源码中判定两个 key 相同的完整条件是：
   ```java
   p.hash == hash && ((k = p.key) == key || (key != null && key.equals(k)))
   ```
   先比较哈希值，再比较引用地址或 `equals()` 结果。命中相同 key 时只替换原有节点的 `value` 并返回旧值，不创建新 `Node`，`size` 也不增加。因此，使用自定义对象作为 `HashMap` 的 key 时，必须同时正确重写 `hashCode()` 和 `equals()`，并尽量避免在放入 `HashMap` 后修改参与哈希计算的字段。
6. **数组里实际存放的是 `Node` 对象引用**：图 2 为了直观地表现桶位与节点的关系，把每个桶的首节点直接画在了 `table` 格子内部；在 JVM 堆内存的实际布局中，`table` 是一个 `Node<K, V>[]` 引用数组，每个数组元素保存的是堆中首节点 `Node` 对象的内存地址引用（空桶对应 `null`），再由每个 `Node` 对象的 `next` 字段依次引用后续的 `Node` 对象。
7. **为什么哈希表查询和随机增删效率都较高**：定位桶位靠数组下标计算，接近 $O(1)$；在桶内增删节点（找到位置后）只需修改链表指针（或调整红黑树），无需像 `ArrayList` 那样整体搬移大量连续元素。只要哈希函数分布均匀、负载因子合理（默认 `DEFAULT_LOAD_FACTOR = 0.75f`）并及时扩容，就能同时兼顾数组的高效定位与链表的高效增删。
