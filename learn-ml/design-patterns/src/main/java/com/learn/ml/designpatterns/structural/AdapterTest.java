package com.learn.ml.designpatterns.structural;

/**
 * 目标接口：客户端期望的接口
 */
interface Target {
    /**
     * 请求方法
     */
    void request();
}

/**
 * 适配者类：需要被适配的类
 */
class Adaptee {
    /**
     * 适配者的特定请求方法
     */
    public void specificRequest() {
        System.out.println("Adaptee's specific request");
    }
}

/**
 * 适配器类：将适配者接口转换为目标接口
 */
class Adapter implements Target {
    // 持有适配者对象
    private Adaptee adaptee;
    
    /**
     * 构造方法：传入适配者对象
     * @param adaptee 适配者对象
     */
    public Adapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }
    
    @Override
    public void request() {
        // 调用适配者的特定方法
        adaptee.specificRequest();
    }
}

/**
 * 适配器模式测试类
 * 适配器模式：将一个类的接口转换成客户希望的另外一个接口
 */
public class AdapterTest {
    public static void main(String[] args) {
        // 创建适配者对象
        Adaptee adaptee = new Adaptee();
        // 创建适配器对象，包装适配者
        Target target = new Adapter(adaptee);
        // 客户端通过目标接口调用适配器的方法
        target.request();
    }
}