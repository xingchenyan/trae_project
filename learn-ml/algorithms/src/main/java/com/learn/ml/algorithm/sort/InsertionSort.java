package com.learn.ml.algorithm.sort;

/**
 * 插入排序
 * 时间复杂度：O(n²)，其中n是数组长度
 * 空间复杂度：O(1)
 * 稳定性：稳定
 */
public class InsertionSort {
    
    /**
     * 插入排序算法实现
     * @param arr 待排序的数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        // 外层循环控制未排序部分
        for (int i = 1; i < n; i++) {
            // 保存当前要插入的元素
            int current = arr[i];
            // 内层循环在已排序部分寻找插入位置
            int j = i - 1;
            while (j >= 0 && arr[j] > current) {
                // 将大于current的元素向右移动
                arr[j + 1] = arr[j];
                j--;
            }
            // 插入current到正确位置
            arr[j + 1] = current;
        }
    }
    
    /**
     * 测试插入排序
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