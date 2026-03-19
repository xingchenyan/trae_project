package com.learn.ml.algorithm.sort;

/**
 * 冒泡排序
 * 时间复杂度：O(n²)，其中n是数组长度
 * 空间复杂度：O(1)
 * 稳定性：稳定
 */
public class BubbleSort {
    
    /**
     * 冒泡排序算法实现
     * @param arr 待排序的数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        // 外层循环控制排序轮数
        for (int i = 0; i < n - 1; i++) {
            // 标记本轮是否发生交换
            boolean swapped = false;
            
            // 内层循环比较相邻元素
            for (int j = 0; j < n - i - 1; j++) {
                // 如果前一个元素大于后一个元素，交换它们
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            
            // 如果本轮没有发生交换，说明数组已经有序，提前结束
            if (!swapped) {
                break;
            }
        }
    }
    
    /**
     * 测试冒泡排序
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