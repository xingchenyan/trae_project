// package com.learn.ml.designpatterns.creational;

// /**
//  * 产品接口：定义产品的公共接口
//  */
// interface Product {
//     /**
//      * 使用产品的方法
//      */
//     void use();
// }

// /**
//  * 具体产品A：实现产品接口
//  */
// class ConcreteProductA implements Product {
//     @Override
//     public void use() {
//         System.out.println("Using Product A");
//     }
// }

// /**
//  * 具体产品B：实现产品接口
//  */
// class ConcreteProductB implements Product {
//     @Override
//     public void use() {
//         System.out.println("Using Product B");
//     }
// }

// /**
//  * 创建者抽象类：定义创建产品的抽象方法
//  */
// abstract class Creator {
//     /**
//      * 创建产品的抽象方法
//      * @return 产品实例
//      */
//     public abstract Product createProduct();
    
//     /**
//      * 使用产品的方法
//      */
//     public void doSomething() {
//         // 调用创建产品的方法
//         Product product = createProduct();
//         // 使用产品
//         product.use();
//     }
// }

// /**
//  * 具体创建者A：实现创建产品A的方法
//  */
// class ConcreteCreatorA extends Creator {
//     @Override
//     public Product createProduct() {
//         return new ConcreteProductA();
//     }
// }

// /**
//  * 具体创建者B：实现创建产品B的方法
//  */
// class ConcreteCreatorB extends Creator {
//     @Override
//     public Product createProduct() {
//         return new ConcreteProductB();
//     }
// }

// /**
//  * 工厂方法模式测试类
//  * 工厂方法模式：定义一个创建对象的接口，但让子类决定要实例化的类是哪一个
//  */
// public class FactoryMethod {
//     public static void main(String[] args) {
//         // 创建具体创建者A
//         Creator creatorA = new ConcreteCreatorA();
//         // 使用创建者A创建并使用产品
//         creatorA.doSomething();
        
//         // 创建具体创建者B
//         Creator creatorB = new ConcreteCreatorB();
//         // 使用创建者B创建并使用产品
//         creatorB.doSomething();
//     }
// }