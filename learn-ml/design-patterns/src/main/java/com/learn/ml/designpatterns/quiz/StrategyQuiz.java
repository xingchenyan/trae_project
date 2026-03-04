package com.learn.ml.designpatterns.quiz;

/**
 * 策略模式测验题
 */
public class StrategyQuiz {
    
    /**
     * 题目1：实现一个排序策略
     * 
     * 要求：
     * 1. 创建一个排序策略接口SortStrategy
     * 2. 实现两种具体排序策略：冒泡排序(BubbleSort)和快速排序(QuickSort)
     * 3. 创建一个排序上下文类SortContext，使用策略
     * 4. 测试不同排序策略的使用
     * 
     * 提示：排序策略接口应包含一个sort方法，接收整型数组作为参数
     */
    
    /**
     * 题目2：实现一个折扣策略
     * 
     * 要求：
     * 1. 创建一个折扣策略接口DiscountStrategy
     * 2. 实现三种具体折扣策略：无折扣(NoDiscount)、固定折扣(FixedDiscount)和百分比折扣(PercentageDiscount)
     * 3. 创建一个购物车类ShoppingCart，使用折扣策略计算最终价格
     * 4. 测试不同折扣策略的使用
     * 
     * 提示：折扣策略接口应包含一个applyDiscount方法，接收原价作为参数，返回折扣后价格
     */
    
    // 答案示例
    /*
    // 题目1答案：排序策略
    interface SortStrategy {
        void sort(int[] array);
    }
    
    class BubbleSort implements SortStrategy {
        @Override
        public void sort(int[] array) {
            System.out.println("使用冒泡排序");
            // 冒泡排序实现
        }
    }
    
    class QuickSort implements SortStrategy {
        @Override
        public void sort(int[] array) {
            System.out.println("使用快速排序");
            // 快速排序实现
        }
    }
    
    class SortContext {
        private SortStrategy strategy;
        
        public void setStrategy(SortStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void sort(int[] array) {
            strategy.sort(array);
        }
    }
    
    // 题目2答案：折扣策略
    interface DiscountStrategy {
        double applyDiscount(double price);
    }
    
    class NoDiscount implements DiscountStrategy {
        @Override
        public double applyDiscount(double price) {
            return price;
        }
    }
    
    class FixedDiscount implements DiscountStrategy {
        private double discountAmount;
        
        public FixedDiscount(double discountAmount) {
            this.discountAmount = discountAmount;
        }
        
        @Override
        public double applyDiscount(double price) {
            return price - discountAmount;
        }
    }
    
    class PercentageDiscount implements DiscountStrategy {
        private double discountPercentage;
        
        public PercentageDiscount(double discountPercentage) {
            this.discountPercentage = discountPercentage;
        }
        
        @Override
        public double applyDiscount(double price) {
            return price * (1 - discountPercentage / 100);
        }
    }
    
    class ShoppingCart {
        private DiscountStrategy discountStrategy;
        
        public void setDiscountStrategy(DiscountStrategy discountStrategy) {
            this.discountStrategy = discountStrategy;
        }
        
        public double calculateFinalPrice(double originalPrice) {
            return discountStrategy.applyDiscount(originalPrice);
        }
    }
    */
}