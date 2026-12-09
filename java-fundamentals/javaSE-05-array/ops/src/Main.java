public class Main {
    public static void main(String[] args) {
        int arr[] = {5, 12, 32, 111, 22, 66, 90, 91, 7, 67};
    }

    /**
     * 获取数组的最大值
     * @param arr 需要查询的数组
     * @return 返回查询到的最大值
     */
    public static int maxElement(int[] arr) {
        // 假设第一个元素的值就是最大值
        int max = arr[0];
        // 遍历数组元素，依次和假设的最大值作比较
        for(int i = 1; i < arr.length; i++) {
            // 取出每个元素的值和value作比较
            if(arr[i] > max) {
                // 推翻假设，更新最大值
                max = arr[i];
            }
        }
        return max;
    }

    /**
     * 根据value值，获取它在数组中的索引位置
     * @param arr 需要查询的数组
     * @param value 需要判断的值
     * @return 找到，则返回第一次出现的索引；未找到，则返回-1
     */
    public static int search(int[] arr, int value) {
        // 遍历数组，把数组中的元素依次和value作比较
        for(int i = 0; i < arr.length; i++) {
            // 取出元素值和value作比较
            if(arr[i] == value) {
                return i; // 找到相同的元素，返回索引位置
            }
        }
        // 未找到，则返回-1
        return -1;
    }

    /**
     * 数组的反转（方式二）
     * @param arr 需要反转的数组
     */
    public static void reverseOrderArray(int[] arr) {
        // 把原数组元素倒序遍历
        for(int i = 0; i < arr.length / 2; i++) {
            // 把数组中的元素收尾交换
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }
}