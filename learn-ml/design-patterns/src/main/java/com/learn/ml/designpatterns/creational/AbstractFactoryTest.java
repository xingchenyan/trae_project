package com.learn.ml.designpatterns.creational;

/**
 * 抽象工厂接口：定义创建一系列相关或相互依赖对象的接口
 */
interface AbstractFactory {
    /**
     * 创建产品A
     * @return 产品A实例
     */
    ProductA createProductA();
    
    /**
     * 创建产品B
     * @return 产品B实例
     */
    ProductB createProductB();
}

/**
 * 产品A接口：定义产品A的公共接口
 */
interface ProductA {
    /**
     * 使用产品A的方法
     */
    void useA();
}

/**
 * 产品B接口：定义产品B的公共接口
 */
interface ProductB {
    /**
     * 使用产品B的方法
     */
    void useB();
}

/**
 * 具体产品A1：实现产品A接口
 */
class ConcreteProductA1 implements ProductA {
    @Override
    public void useA() {
        System.out.println("Using Product A1");
    }
}

/**
 * 具体产品A2：实现产品A接口
 */
class ConcreteProductA2 implements ProductA {
    @Override
    public void useA() {
        System.out.println("Using Product A2");
    }
}

/**
 * 具体产品B1：实现产品B接口
 */
class ConcreteProductB1 implements ProductB {
    @Override
    public void useB() {
        System.out.println("Using Product B1");
    }
}

/**
 * 具体产品B2：实现产品B接口
 */
class ConcreteProductB2 implements ProductB {
    @Override
    public void useB() {
        System.out.println("Using Product B2");
    }
}

/**
 * 具体工厂1：实现抽象工厂接口，创建产品族1
 */
class ConcreteFactory1 implements AbstractFactory {
    @Override
    public ProductA createProductA() {
        return new ConcreteProductA1();
    }
    
    @Override
    public ProductB createProductB() {
        return new ConcreteProductB1();
    }
}

/**
 * 具体工厂2：实现抽象工厂接口，创建产品族2
 */
class ConcreteFactory2 implements AbstractFactory {
    @Override
    public ProductA createProductA() {
        return new ConcreteProductA2();
    }
    
    @Override
    public ProductB createProductB() {
        return new ConcreteProductB2();
    }
}

/**
 * 抽象工厂模式测试类
 * 抽象工厂模式：提供一个创建一系列相关或相互依赖对象的接口，而无需指定它们具体的类
 */
public class AbstractFactoryTest {
    public static void main(String[] args) {
        // 创建具体工厂1
        AbstractFactory factory1 = new ConcreteFactory1();
        // 使用工厂1创建产品A1和B1
        ProductA productA1 = factory1.createProductA();
        ProductB productB1 = factory1.createProductB();
        productA1.useA();
        productB1.useB();
        
        // 创建具体工厂2
        AbstractFactory factory2 = new ConcreteFactory2();
        // 使用工厂2创建产品A2和B2
        ProductA productA2 = factory2.createProductA();
        ProductB productB2 = factory2.createProductB();
        productA2.useA();
        productB2.useB();
    }
}