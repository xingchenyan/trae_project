package com.learn.ml.algorithm.sort;

/**
 * 快速排序
 * 时间复杂度：平均O(n log n)，最坏O(n²)，其中n是数组长度
 * 空间复杂度：O(log n)
 * 稳定性：不稳定
 */
public class QuickSort {
    
    /**
     * 快速排序算法实现
     * @param arr 待排序的数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        // 调用快速排序的核心方法
        quickSort(arr, 0, arr.length - 1);
    }
    
    /**
     * 快速排序的核心方法
     * @param arr 待排序的数组
     * @param left 左边界
     * @param right 右边界
     */
    private static void quickSort(int[] arr, int left, int right) {
        if (left < right) {
            // 分区操作，返回基准元素的位置
            int pivotIndex = partition(arr, left, right);
            // 递归排序左半部分
            quickSort(arr, left, pivotIndex - 1);
            // 递归排序右半部分
            quickSort(arr, pivotIndex + 1, right);
        }
    }
    
    /**
     * 分区操作
     * @param arr 待排序的数组
     * @param left 左边界
     * @param right 右边界
     * @return 基准元素的位置
     */
    private static int partition(int[] arr, int left, int right) {
        // 选择最右边的元素作为基准
        int pivot = arr[right];
        // i表示小于基准的元素的边界
        int i = left - 1;
        
        // 遍历数组，将小于基准的元素移到左边
        for (int j = left; j < right; j++) {
            if (arr[j] <= pivot) {
                i++;
                // 交换元素
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        // 将基准元素放到正确的位置
        int temp = arr[i + 1];
        arr[i + 1] = arr[right];
        arr[right] = temp;
        
        return i + 1;
    }
    
    /**
     * 测试快速排序
     */
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("排序前：");
        printArray(arr);
        
        sort(arr);
        
        System.out.println("排序后：");
        printArray(arr);
    }
    
    /**
     * 打印数组
     * @param arr 要打印的数组
     */
    private static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}