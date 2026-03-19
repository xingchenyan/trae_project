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
    public interface SortStrategy {
        void sort(int[] array);
    }

    public class SortStrategyA implements SortStrategy {
        @Override
        public void sort(int[] array) {
            bubbleSort(array);
        }
    }

    public class SortStrategyB implements SortStrategy {
        @Override
        public void sort(int[] array) {
            quickSort(array, 0, array.length - 1);
        }
    }

    class SortContext{
        private SortStrategy sortStrategy;
        
        public SortContext(SortStrategy sortStrategy) {
            this.sortStrategy = sortStrategy;
        }
        
        public void sort(int[] array) {
            sortStrategy.sort(array);
        }
    }

    public static void main(String[] args) {
        int[] array = {3, 6, 8, 10, 1, 2, 1};
        
        // 使用冒泡排序策略
        StrategyQuiz quiz = new StrategyQuiz();
        SortContext context = quiz.new SortContext(quiz.new SortStrategyA());
        context.sort(array);
        System.out.println("冒泡排序结果: " + java.util.Arrays.toString(array));
        
        // 使用快速排序策略
        context = quiz.new SortContext(quiz.new SortStrategyB());
        context.sort(array);
        System.out.println("快速排序结果: " + java.util.Arrays.toString(array));
    }

    // 快速排序算法
    // 快速排序是一种分治算法，通过选择一个基准元素将数组分为两部分，
    // 一部分小于基准，一部分大于基准，然后递归地对这两部分进行排序。
    public void quickSort(int[] array, int low, int high) {
        if (low < high) {
            // 分区，将数组分为两部分
            int pi = partition(array, low, high);
            
            // 递归排序左子数组
            quickSort(array, low, pi - 1);
            // 递归排序右子数组
            quickSort(array, pi + 1, high);
        }
    }
    
    // 分区函数，用于将数组分为两部分
    private int partition(int[] array, int low, int high) {
        int pivot = array[high]; // 选择最后一个元素作为基准
        int i = (low - 1); // 小于基准的元素索引
        
        for (int j = low; j < high; j++) {
            // 如果当前元素小于等于基准
            if (array[j] <= pivot) {
                i++;
                
                // 交换array[i]和array[j]
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        
        // 交换array[i+1]和array[high]（即基准元素）
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        
        return i + 1;
    }
    
    // 写一个冒泡排序算法
    public void bubbleSort(int[] array) {
        int n = array.length;
        // 内层控制比较次数，外层控制轮数
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    // 交换array[j]和array[j+1]
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
    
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