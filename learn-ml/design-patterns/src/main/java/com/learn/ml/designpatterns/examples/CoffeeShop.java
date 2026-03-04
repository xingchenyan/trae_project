package com.learn.ml.designpatterns.examples;

/**
 * 饮料接口：定义饮料的基本行为
 */
interface Beverage {
    /**
     * 获取饮料描述
     * @return 饮料描述
     */
    String getDescription();
    
    /**
     * 获取饮料价格
     * @return 饮料价格
     */
    double cost();
}

/**
 * 具体饮料：浓缩咖啡
 */
class Espresso implements Beverage {
    @Override
    public String getDescription() {
        return "浓缩咖啡";
    }
    
    @Override
    public double cost() {
        return 2.00;
    }
}

/**
 * 具体饮料：美式咖啡
 */
class Americano implements Beverage {
    @Override
    public String getDescription() {
        return "美式咖啡";
    }
    
    @Override
    public double cost() {
        return 1.50;
    }
}

/**
 * 装饰器抽象类：实现饮料接口，并持有饮料对象
 */
abstract class CondimentDecorator implements Beverage {
    protected Beverage beverage;
    
    public CondimentDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription();
    }
    
    @Override
    public double cost() {
        return beverage.cost();
    }
}

/**
 * 具体装饰器：牛奶
 */
class Milk extends CondimentDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", 牛奶";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.50;
    }
}

/**
 * 具体装饰器：糖
 */
class Sugar extends CondimentDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", 糖";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.20;
    }
}

/**
 * 具体装饰器：巧克力
 */
class Chocolate extends CondimentDecorator {
    public Chocolate(Beverage beverage) {
        super(beverage);
    }
    
    @Override
    public String getDescription() {
        return beverage.getDescription() + ", 巧克力";
    }
    
    @Override
    public double cost() {
        return beverage.cost() + 0.80;
    }
}

/**
 * 咖啡店示例：使用装饰器模式为咖啡添加各种调料
 */
public class CoffeeShop {
    public static void main(String[] args) {
        // 点一杯浓缩咖啡
        System.out.println("=== 点一杯浓缩咖啡 ===");
        Beverage espresso = new Espresso();
        System.out.println(espresso.getDescription() + "，价格：$" + espresso.cost());
        
        // 点一杯加牛奶的美式咖啡
        System.out.println("\n=== 点一杯加牛奶的美式咖啡 ===");
        Beverage americanoWithMilk = new Milk(new Americano());
        System.out.println(americanoWithMilk.getDescription() + "，价格：$" + americanoWithMilk.cost());
        
        // 点一杯加牛奶、糖和巧克力的浓缩咖啡
        System.out.println("\n=== 点一杯加牛奶、糖和巧克力的浓缩咖啡 ===");
        Beverage fancyCoffee = new Chocolate(new Sugar(new Milk(new Espresso())));
        System.out.println(fancyCoffee.getDescription() + "，价格：$" + fancyCoffee.cost());
    }
}