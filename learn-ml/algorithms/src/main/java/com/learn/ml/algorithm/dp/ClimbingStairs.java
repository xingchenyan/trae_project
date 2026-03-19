package com.learn.ml.algorithm.dp;

/**
 * 爬楼梯问题
 * 问题描述：有n级台阶，每次可以爬1级或2级，求有多少种不同的爬法
 * 时间复杂度：O(n)
 * 空间复杂度：O(1)
 */
public class ClimbingStairs {
    
    /**
     * 动态规划实现爬楼梯问题
     * @param n 台阶数
     * @return 不同的爬法数
     */
    public static int climbStairs(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        
        // 初始状态
        int prev = 1; // 第1级台阶的爬法数
        int curr = 2; // 第2级台阶的爬法数
        
        // 状态转移
        for (int i = 3; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        
        return curr;
    }
    
    /**
     * 递归实现爬楼梯问题（效率低）
     * @param n 台阶数
     * @return 不同的爬法数
     */
    public static int climbStairsRecursive(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }
        return climbStairsRecursive(n - 1) + climbStairsRecursive(n - 2);
    }
    
    /**
     * 测试爬楼梯问题
     */
    public static void main(String[] args) {
        int n = 10;
        System.out.println("爬 " + n + " 级台阶的不同爬法数（动态规划）: " + climbStairs(n));
        System.out.println("爬 " + n + " 级台阶的不同爬法数（递归）: " + climbStairsRecursive(n));
    }
}