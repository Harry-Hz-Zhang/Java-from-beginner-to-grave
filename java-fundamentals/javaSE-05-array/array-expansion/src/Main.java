/**
 *     关于数组的扩容：
 *         1. 数组长度是不可变的，如果满了怎么办？
 *             扩容。
 *         2. 怎么扩容？
 *             通常的方式是创建一个更大的数组，将原数组的内容拷贝到新数组当中。完成扩容。
 *
 *         3. 因此扩容就涉及到数组的拷贝问题了。怎么拷贝？
 *             第一种方式：调用 Arrays.copyOf() 或者 Arrays.copyOfRange()
 *             第二种方式：调用 System类中提供的 arraycopy() 方法。
 *             注意：copyOf / copyOfRange 底层调用的还是 System.arraycopy() 方法。
 *
 *         4. 注意程序的优化：
 *             尽可能的在创建数组的时候，预测一下数组中即将要存储的数据量，根据预估的数据量
 *             给定合适的容量，减少数组的扩容次数，提高效率。
 *
 *         5. 关于 System.arraycopy() 方法的使用：
 *             public static native void arraycopy(Object src, int  srcPos,Object dest, int destPos,int length);
 *             是一个静态的方法，并且是一个native的方法。
 *             关于方法的参数：
 *                 Object src   之前的数组
 *                 int srcPos   从第几位开始 copy
 *                 Object dest  目标数组
 *                 int destPos  从第几位开始 copy
 *                 int length   复制长度
 */

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dest = new int[src.length * 2];

        System.arraycopy(src, 0, dest, 0, src.length);
        System.out.println(Arrays.toString(dest));

        int[] des = Arrays.copyOf(src, src.length * 2 + 1);
        System.out.println(Arrays.toString(des));
    }
}