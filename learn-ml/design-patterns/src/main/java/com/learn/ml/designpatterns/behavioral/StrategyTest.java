package com.learn.ml.designpatterns.behavioral;

/**
 * 策略接口：定义所有支持的算法的公共接口
 */
interface Strategy {
    /**
     * 执行策略方法
     */
    void execute();
}

/**
 * 具体策略A：实现策略接口的具体算法
 */
class ConcreteStrategyA implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略A");
    }
}

/**
 * 具体策略B：实现策略接口的另一种具体算法
 */
class ConcreteStrategyB implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略B");
    }
}

/**
 * 上下文类：使用策略的类
 */
class Context {
    // 持有策略对象的引用
    private Strategy strategy;
    
    /**
     * 构造方法：设置策略
     * @param strategy 策略对象
     */
    public Context(Strategy strategy) {
        this.strategy = strategy;
    }
    
    /**
     * 设置策略
     * @param strategy 新的策略对象
     */
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    
    /**
     * 执行策略
     */
    public void executeStrategy() {
        strategy.execute();
    }
}

/**
 * 策略模式测试类
 * 策略模式：定义一系列算法，把它们封装起来，并且使它们可相互替换
 */
public class StrategyTest {
    public static void main(String[] args) {
        // 创建策略对象
        Strategy strategyA = new ConcreteStrategyA();
        Strategy strategyB = new ConcreteStrategyB();
        
        // 创建上下文对象并设置策略A
        Context context = new Context(strategyA);
        System.out.println("使用策略A：");
        context.executeStrategy();
        
        // 切换到策略B
        System.out.println("\n切换到策略B：");
        context.setStrategy(strategyB);
        context.executeStrategy();
    }
}