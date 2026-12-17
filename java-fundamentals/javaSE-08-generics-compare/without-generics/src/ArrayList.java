/**
 * 1. ArrayList 集合的底层采用的数据结构依然是数组
 * 2. 集合依然是一种容器
 */
import java.util.Arrays;

public class ArrayList {
    /**
     * 用于存储数据的数组
     */
    Object[] elementData;
    /**
     * 存储实际添加元素的个数
     */
    int size;

    public ArrayList() {
        this(5);
    }
    public ArrayList(int cap) {
        this.elementData = new Object[cap];
    }

    /**
     * 向集合中添加元素
     * @param e
     */
    public void add(Object e) {
        if (size >= this.elementData.length) {
            this.elementData = Arrays.copyOf(this.elementData, this.elementData.length * 2 + 1);
        }
        this.elementData[size++] = e;
    }

    /**
     * 根据索引获得元素
     * @param index 索引值
     * @return 返回index对应的元素
     */
    public Object get(int index) {
        // 如果index取值不合法，则就抛出数组索引越界异常
        if (index < 0 || index >= elementData.length)
            throw new ArrayIndexOutOfBoundsException("数组索引越界异常");
        // 返回index对应的元素值
        return elementData[index];
    }

    /**
     * 获取当前数组存储元素的个数
     * @return
     */
    public int size() {
        return this.size;
    }
}
