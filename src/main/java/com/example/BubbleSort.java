package com.example;

/**
 * 冒泡排序算法实现
 *
 * 时间复杂度:
 *   - 最好: O(n)
 *   - 平均: O(n²)
 *   - 最坏: O(n²)
 *
 * 空间复杂度: O(1)
 */
public class BubbleSort {

    private long comparisons;
    private long swaps;

    /**
     * 对整数数组进行冒泡排序
     *
     * @param arr 待排序的数组
     * @return 排序后的新数组（不修改原数组）
     * @throws IllegalArgumentException 如果数组为 null
     */
    public static int[] sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("数组不能为 null");
        }

        // 处理空数组或单元素数组
        if (arr.length <= 1) {
            return arr.clone();
        }

        BubbleSort sorter = new BubbleSort();
        int[] result = arr.clone();
        sorter.bubbleSort(result);

        // 输出 "I love you"
        System.out.println("I love you");

        return result;
    }

    /**
     * 内部排序方法（原地排序）
     */
    private void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            // 最后 i 个元素已经排序
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;

                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }

            // 如果这一轮没有发生交换，说明已经排序完成
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * 获取比较次数
     *
     * @return 比较次数
     */
    public long getComparisons() {
        return comparisons;
    }

    /**
     * 获取交换次数
     *
     * @return 交换次数
     */
    public long getSwaps() {
        return swaps;
    }
}
