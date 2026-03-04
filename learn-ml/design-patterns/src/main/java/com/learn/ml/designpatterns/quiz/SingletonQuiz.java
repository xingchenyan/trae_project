package com.learn.ml.designpatterns.quiz;

/**
 * 单例模式测验题
 */
public class SingletonQuiz {
    
    /**
     * 题目1：实现一个线程安全的单例模式
     * 
     * 要求：
     * 1. 创建一个名为Singleton的类
     * 2. 确保该类只有一个实例
     * 3. 提供一个全局访问点
     * 4. 实现线程安全
     * 
     * 提示：可以使用双重检查锁定或静态内部类的方式
     */
    
    /**
     * 题目2：实现一个懒加载的单例模式
     * 
     * 要求：
     * 1. 创建一个名为LazySingleton的类
     * 2. 确保该类只有一个实例
     * 3. 实现懒加载（即第一次使用时才创建实例）
     * 4. 提供一个全局访问点
     * 
     * 提示：可以使用静态内部类的方式实现
     */
    
    // 答案示例
    /*
    // 题目1答案：线程安全的单例模式（双重检查锁定）
    public class Singleton {
        private static volatile Singleton instance;
        
        private Singleton() {
        }
        
        public static Singleton getInstance() {
            if (instance == null) {
                synchronized (Singleton.class) {
                    if (instance == null) {
                        instance = new Singleton();
                    }
                }
            }
            return instance;
        }
    }
    
    // 题目2答案：懒加载的单例模式（静态内部类）
    public class LazySingleton {
        private LazySingleton() {
        }
        
        private static class SingletonHolder {
            private static final LazySingleton INSTANCE = new LazySingleton();
        }
        
        public static LazySingleton getInstance() {
            return SingletonHolder.INSTANCE;
        }
    }
    */
}