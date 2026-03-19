package com.learn.ml.algorithm.problems;

/**
 * 最大子数组和
 * 问题描述：给定一个整数数组 nums，找到一个具有最大和的连续子数组（子数组最少包含一个元素），返回其最大和
 * 时间复杂度：O(n)
 * 空间复杂度：O(1)
 */
public class MaximumSubarray {
    
    /**
     * 最大子数组和算法实现（动态规划）
     * @param nums 整数数组
     * @return 最大子数组和
     */
    public static int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        // 初始化当前子数组和和最大子数组和
        int currentSum = nums[0];
        int maxSum = nums[0];
        
        // 遍历数组
        for (int i = 1; i < nums.length; i++) {
            // 如果当前子数组和小于0，重新开始计算子数组和
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            // 更新最大子数组和
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
    
    /**
     * 测试最大子数组和
     */
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("最大子数组和：" + maxSubArray(nums)); // 6
    }
}