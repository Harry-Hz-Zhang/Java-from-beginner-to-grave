/**
 * 采用泛型的方式书写
 */
import java.util.Arrays;

public class ArrayList<E> {  // 定义一个泛型，这里的 E 是一个形参
    /**
     * 用于存储数据的数组
     */
    private E[] elementData;
    /**
     * 存储实际添加元素的个数
     */
    int size;

    public ArrayList() {
        this(5);
    }
    public ArrayList(int cap) {
        this.elementData = (E[])new Object[cap];
    }

    /**
     * 向集合中添加元素
     * @param e
     */
    public void add(E e) {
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
    public E get(int index) {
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
