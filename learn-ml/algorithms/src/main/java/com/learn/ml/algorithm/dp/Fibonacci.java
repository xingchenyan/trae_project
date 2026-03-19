package com.learn.ml.algorithm.dp;

/**
 * 斐波那契数列
 * 时间复杂度：O(n)
 * 空间复杂度：O(1)
 */
public class Fibonacci {
    
    /**
     * 动态规划实现斐波那契数列
     * @param n 第n个斐波那契数
     * @return 第n个斐波那契数
     */
    public static int fib(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // 初始状态
        int prev = 0; // F(0)
        int curr = 1; // F(1)
        
        // 状态转移
        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        
        return curr;
    }
    
    /**
     * 递归实现斐波那契数列（效率低）
     * @param n 第n个斐波那契数
     * @return 第n个斐波那契数
     */
    public static int fibRecursive(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }
    
    /**
     * 测试斐波那契数列
     */
    public static void main(String[] args) {
        int n = 10;
        System.out.println("第 " + n + " 个斐波那契数（动态规划）: " + fib(n));
        System.out.println("第 " + n + " 个斐波那契数（递归）: " + fibRecursive(n));
        
        // 打印前10个斐波那契数
        System.out.println("前10个斐波那契数：");
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }
}