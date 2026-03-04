package com.learn.ml.designpatterns.quiz;

/**
 * 工厂方法模式测验题
 */
public class FactoryMethodQuiz {
    
    /**
     * 题目1：实现一个文档工厂
     * 
     * 要求：
     * 1. 创建一个文档接口Document
     * 2. 实现两种具体文档：WordDocument和PdfDocument
     * 3. 创建一个文档工厂接口DocumentFactory
     * 4. 实现两种具体工厂：WordDocumentFactory和PdfDocumentFactory
     * 5. 测试不同工厂创建不同类型的文档
     * 
     * 提示：文档接口应包含一个read方法
     */
    
    /**
     * 题目2：实现一个交通工具工厂
     * 
     * 要求：
     * 1. 创建一个交通工具接口Vehicle
     * 2. 实现两种具体交通工具：Car和Bicycle
     * 3. 创建一个交通工具工厂接口VehicleFactory
     * 4. 实现两种具体工厂：CarFactory和BicycleFactory
     * 5. 测试不同工厂创建不同类型的交通工具
     * 
     * 提示：交通工具接口应包含一个run方法
     */
    
    // 答案示例
    /*
    // 题目1答案：文档工厂
    interface Document {
        void read();
    }
    
    class WordDocument implements Document {
        @Override
        public void read() {
            System.out.println("读取Word文档");
        }
    }
    
    class PdfDocument implements Document {
        @Override
        public void read() {
            System.out.println("读取PDF文档");
        }
    }
    
    interface DocumentFactory {
        Document createDocument();
    }
    
    class WordDocumentFactory implements DocumentFactory {
        @Override
        public Document createDocument() {
            return new WordDocument();
        }
    }
    
    class PdfDocumentFactory implements DocumentFactory {
        @Override
        public Document createDocument() {
            return new PdfDocument();
        }
    }
    
    // 题目2答案：交通工具工厂
    interface Vehicle {
        void run();
    }
    
    class Car implements Vehicle {
        @Override
        public void run() {
            System.out.println("汽车行驶");
        }
    }
    
    class Bicycle implements Vehicle {
        @Override
        public void run() {
            System.out.println("自行车行驶");
        }
    }
    
    interface VehicleFactory {
        Vehicle createVehicle();
    }
    
    class CarFactory implements VehicleFactory {
        @Override
        public Vehicle createVehicle() {
            return new Car();
        }
    }
    
    class BicycleFactory implements VehicleFactory {
        @Override
        public Vehicle createVehicle() {
            return new Bicycle();
        }
    }
    */
}