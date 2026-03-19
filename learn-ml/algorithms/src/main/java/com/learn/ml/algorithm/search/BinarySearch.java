package com.learn.ml.algorithm.search;

/**
 * 二分搜索
 * 时间复杂度：O(log n)，其中n是数组长度
 * 空间复杂度：O(1)
 * 注意：二分搜索要求数组是有序的
 */
public class BinarySearch {
    
    /**
     * 二分搜索算法实现（迭代版）
     * @param arr 待搜索的有序数组
     * @param target 目标值
     * @return 目标值在数组中的索引，若不存在则返回-1
     */
    public static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        
        int left = 0;
        int right = arr.length - 1;
        
        // 当左边界小于等于右边界时继续搜索
        while (left <= right) {
            // 计算中间位置，避免溢出
            int mid = left + (right - left) / 2;
            
            // 如果找到目标值，返回索引
            if (arr[mid] == target) {
                return mid;
            }
            // 如果目标值小于中间值，在左半部分搜索
            else if (arr[mid] > target) {
                right = mid - 1;
            }
            // 如果目标值大于中间值，在右半部分搜索
            else {
                left = mid + 1;
            }
        }
        
        // 未找到目标值
        return -1;
    }
    
    /**
     * 二分搜索算法实现（递归版）
     * @param arr 待搜索的有序数组
     * @param target 目标值
     * @param left 左边界
     * @param right 右边界
     * @return 目标值在数组中的索引，若不存在则返回-1
     */
    public static int searchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1;
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid;
        } else if (arr[mid] > target) {
            return searchRecursive(arr, target, left, mid - 1);
        } else {
            return searchRecursive(arr, target, mid + 1, right);
        }
    }
    
    /**
     * 测试二分搜索
     */
    public static void main(String[] args) {
        int[] arr = {11, 12, 22, 25, 34, 64, 90}; // 有序数组
        int target = 22;
        
        // 测试迭代版
        int result = search(arr, target);
        if (result != -1) {
            System.out.println("迭代版：元素 " + target + " 在数组中的索引是: " + result);
        } else {
            System.out.println("迭代版：元素 " + target + " 不在数组中");
        }
        
        // 测试递归版
        result = searchRecursive(arr, target, 0, arr.length - 1);
        if (result != -1) {
            System.out.println("递归版：元素 " + target + " 在数组中的索引是: " + result);
        } else {
            System.out.println("递归版：元素 " + target + " 不在数组中");
        }
    }
}