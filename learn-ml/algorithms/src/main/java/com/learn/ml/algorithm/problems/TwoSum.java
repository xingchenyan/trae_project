package com.learn.ml.algorithm.problems;

import java.util.HashMap;
import java.util.Map;

/**
 * 两数之和
 * 问题描述：给定一个整数数组 nums 和一个目标值 target，找出并返回两个数的索引，使得它们的和等于目标值
 * 时间复杂度：O(n)
 * 空间复杂度：O(n)
 */
public class TwoSum {
    
    /**
     * 两数之和算法实现
     * @param nums 整数数组
     * @param target 目标值
     * @return 两个数的索引数组
     */
    public static int[] twoSum(int[] nums, int target) {
        // 使用哈希表存储已经遍历过的元素及其索引
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            // 计算当前元素需要的补数
            int complement = target - nums[i];
            
            // 如果补数在哈希表中，说明找到了答案
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            
            // 将当前元素及其索引加入哈希表
            map.put(nums[i], i);
        }
        
        // 没有找到答案，返回空数组
        return new int[0];
    }
    
    /**
     * 测试两数之和
     */
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSum(nums, target);
        System.out.println("两数之和为 " + target + " 的索引是：[" + result[0] + ", " + result[1] + "]");
    }
}