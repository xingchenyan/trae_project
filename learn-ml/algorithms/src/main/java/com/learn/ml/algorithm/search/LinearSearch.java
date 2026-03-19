package com.learn.ml.algorithm.search;

/**
 * 线性搜索
 * 时间复杂度：O(n)，其中n是数组长度
 * 空间复杂度：O(1)
 */
public class LinearSearch {
    
    /**
     * 线性搜索算法实现
     * @param arr 待搜索的数组
     * @param target 目标值
     * @return 目标值在数组中的索引，若不存在则返回-1
     */
    public static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        
        // 遍历数组，逐个比较元素
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        
        // 未找到目标值
        return -1;
    }
    
    /**
     * 测试线性搜索
     */
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int target = 22;
        
        int result = search(arr, target);
        if (result != -1) {
            System.out.println("元素 " + target + " 在数组中的索引是: " + result);
        } else {
            System.out.println("元素 " + target + " 不在数组中");
        }
    }
}