package com.learn.ml.designpatterns.quiz;

/**
 * 抽象工厂模式测验题
 */
public class AbstractFactoryQuiz {
    
    /**
     * 题目1：实现一个家具工厂
     * 
     * 要求：
     * 1. 创建椅子接口Chair和桌子接口Table
     * 2. 实现两种风格的家具：现代风格(ModernChair, ModernTable)和古典风格(ClassicChair, ClassicTable)
     * 3. 创建家具工厂接口FurnitureFactory
     * 4. 实现两种具体工厂：ModernFurnitureFactory和ClassicFurnitureFactory
     * 5. 测试不同工厂创建不同风格的家具组合
     * 
     * 提示：每个具体工厂应能创建同一种风格的椅子和桌子
     */
    
    /**
     * 题目2：实现一个电子设备工厂
     * 
     * 要求：
     * 1. 创建手机接口Phone和电脑接口Computer
     * 2. 实现两种品牌的设备：苹果(ApplePhone, AppleComputer)和三星(SamsungPhone, SamsungComputer)
     * 3. 创建电子设备工厂接口DeviceFactory
     * 4. 实现两种具体工厂：AppleFactory和SamsungFactory
     * 5. 测试不同工厂创建不同品牌的设备组合
     * 
     * 提示：每个具体工厂应能创建同一个品牌的手机和电脑
     */
    
    // 答案示例
    /*
    // 题目1答案：家具工厂
    interface Chair {
        void sitOn();
    }
    
    interface Table {
        void putOn();
    }
    
    class ModernChair implements Chair {
        @Override
        public void sitOn() {
            System.out.println("坐在现代风格椅子上");
        }
    }
    
    class ModernTable implements Table {
        @Override
        public void putOn() {
            System.out.println("放在现代风格桌子上");
        }
    }
    
    class ClassicChair implements Chair {
        @Override
        public void sitOn() {
            System.out.println("坐在古典风格椅子上");
        }
    }
    
    class ClassicTable implements Table {
        @Override
        public void putOn() {
            System.out.println("放在古典风格桌子上");
        }
    }
    
    interface FurnitureFactory {
        Chair createChair();
        Table createTable();
    }
    
    class ModernFurnitureFactory implements FurnitureFactory {
        @Override
        public Chair createChair() {
            return new ModernChair();
        }
        
        @Override
        public Table createTable() {
            return new ModernTable();
        }
    }
    
    class ClassicFurnitureFactory implements FurnitureFactory {
        @Override
        public Chair createChair() {
            return new ClassicChair();
        }
        
        @Override
        public Table createTable() {
            return new ClassicTable();
        }
    }
    
    // 题目2答案：电子设备工厂
    interface Phone {
        void call();
    }
    
    interface Computer {
        void work();
    }
    
    class ApplePhone implements Phone {
        @Override
        public void call() {
            System.out.println("使用苹果手机打电话");
        }
    }
    
    class AppleComputer implements Computer {
        @Override
        public void work() {
            System.out.println("使用苹果电脑工作");
        }
    }
    
    class SamsungPhone implements Phone {
        @Override
        public void call() {
            System.out.println("使用三星手机打电话");
        }
    }
    
    class SamsungComputer implements Computer {
        @Override
        public void work() {
            System.out.println("使用三星电脑工作");
        }
    }
    
    interface DeviceFactory {
        Phone createPhone();
        Computer createComputer();
    }
    
    class AppleFactory implements DeviceFactory {
        @Override
        public Phone createPhone() {
            return new ApplePhone();
        }
        
        @Override
        public Computer createComputer() {
            return new AppleComputer();
        }
    }
    
    class SamsungFactory implements DeviceFactory {
        @Override
        public Phone createPhone() {
            return new SamsungPhone();
        }
        
        @Override
        public Computer createComputer() {
            return new SamsungComputer();
        }
    }
    */
}