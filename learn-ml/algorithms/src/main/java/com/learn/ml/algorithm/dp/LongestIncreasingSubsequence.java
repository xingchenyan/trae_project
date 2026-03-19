package com.learn.ml.algorithm.dp;

/**
 * 最长递增子序列
 * 问题描述：给定一个无序的整数数组，找到其中最长递增子序列的长度
 * 时间复杂度：O(n²)
 * 空间复杂度：O(n)
 */
public class LongestIncreasingSubsequence {
    
    /**
     * 动态规划实现最长递增子序列
     * @param nums 输入数组
     * @return 最长递增子序列的长度
     */
    public static int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        // dp[i] 表示以 nums[i] 结尾的最长递增子序列的长度
        int[] dp = new int[n];
        
        // 初始化，每个元素自身构成一个长度为1的子序列
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }
        
        // 状态转移
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        
        // 找出dp数组中的最大值
        int maxLength = 0;
        for (int i = 0; i < n; i++) {
            maxLength = Math.max(maxLength, dp[i]);
        }
        
        return maxLength;
    }
    
    /**
     * 测试最长递增子序列
     */
    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("最长递增子序列的长度: " + lengthOfLIS(nums));
    }
}