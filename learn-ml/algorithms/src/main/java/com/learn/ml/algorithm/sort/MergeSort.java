package com.learn.ml.algorithm.sort;

/**
 * 归并排序
 * 时间复杂度：O(n log n)，其中n是数组长度
 * 空间复杂度：O(n)
 * 稳定性：稳定
 */
public class MergeSort {
    
    /**
     * 归并排序算法实现
     * @param arr 待排序的数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        // 辅助数组
        int[] temp = new int[arr.length];
        // 调用归并排序的核心方法
        mergeSort(arr, 0, arr.length - 1, temp);
    }
    
    /**
     * 归并排序的核心方法
     * @param arr 待排序的数组
     * @param left 左边界
     * @param right 右边界
     * @param temp 辅助数组
     */
    private static void mergeSort(int[] arr, int left, int right, int[] temp) {
        if (left < right) {
            // 计算中间位置
            int mid = left + (right - left) / 2;
            // 递归排序左半部分
            mergeSort(arr, left, mid, temp);
            // 递归排序右半部分
            mergeSort(arr, mid + 1, right, temp);
            // 合并两个有序子数组
            merge(arr, left, mid, right, temp);
        }
    }
    
    /**
     * 合并两个有序子数组
     * @param arr 原数组
     * @param left 左边界
     * @param mid 中间位置
     * @param right 右边界
     * @param temp 辅助数组
     */
    private static void merge(int[] arr, int left, int mid, int right, int[] temp) {
        // 左子数组的起始位置
        int i = left;
        // 右子数组的起始位置
        int j = mid + 1;
        // 辅助数组的起始位置
        int k = 0;
        
        // 比较两个子数组的元素，将较小的元素放入辅助数组
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        
        // 处理左子数组剩余的元素
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        
        // 处理右子数组剩余的元素
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        
        // 将辅助数组中的元素复制回原数组
        k = 0;
        while (left <= right) {
            arr[left++] = temp[k++];
        }
    }
    
    /**
     * 测试归并排序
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