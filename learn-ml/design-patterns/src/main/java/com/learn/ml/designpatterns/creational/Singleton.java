package com.learn.ml.designpatterns.creational;

/**
 * 单例模式：确保一个类只有一个实例，并提供一个全局访问点
 */
public class Singleton {
    // 静态变量，存储唯一实例
    private static Singleton instance;
    
    /**
     * 私有构造函数：防止外部直接实例化
     */
    private Singleton() {
        // 私有构造函数，防止外部实例化
    }
    
    /**
     * 获取单例实例的静态方法
     * @return 唯一的Singleton实例
     */
    public static synchronized Singleton getInstance() {
        // 双重检查锁定：先检查实例是否存在，不存在才进入同步块
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    
    /**
     * 示例方法：展示单例的功能
     */
    public void showMessage() {
        System.out.println("Hello from Singleton pattern!");
    }
}