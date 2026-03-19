package com.learn.ml.algorithm.sort;

/**
 * 堆排序
 * 时间复杂度：O(n log n)，其中n是数组长度
 * 空间复杂度：O(1)
 * 稳定性：不稳定
 */
public class HeapSort {
    
    /**
     * 堆排序算法实现
     * @param arr 待排序的数组
     */
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        
        int n = arr.length;
        
        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        
        // 逐个提取元素
        for (int i = n - 1; i > 0; i--) {
            // 将当前根节点（最大值）移到末尾
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            
            // 对剩余的堆进行调整
            heapify(arr, i, 0);
        }
    }
    
    /**
     * 调整堆
     * @param arr 待调整的数组
     * @param n 堆的大小
     * @param i 要调整的节点索引
     */
    private static void heapify(int[] arr, int n, int i) {
        // 初始化最大值为当前节点
        int largest = i;
        // 左子节点索引
        int left = 2 * i + 1;
        // 右子节点索引
        int right = 2 * i + 2;
        
        // 如果左子节点大于当前节点，更新最大值
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        
        // 如果右子节点大于当前最大值，更新最大值
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }
        
        // 如果最大值不是当前节点，交换它们并继续调整
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            
            // 递归调整受影响的子堆
            heapify(arr, n, largest);
        }
    }
    
    /**
     * 测试堆排序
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