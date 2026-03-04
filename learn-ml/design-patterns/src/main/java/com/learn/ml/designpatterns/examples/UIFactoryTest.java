package com.learn.ml.designpatterns.examples;

/**
 * 按钮接口：定义按钮的行为
 */
interface Button {
    /**
     * 绘制按钮
     */
    void paint();
}

/**
 * 文本框接口：定义文本框的行为
 */
interface TextField {
    /**
     * 绘制文本框
     */
    void paint();
}

/**
 * UI工厂接口：定义创建UI组件的方法
 */
interface UIFactory {
    /**
     * 创建按钮
     * @return 按钮实例
     */
    Button createButton();
    
    /**
     * 创建文本框
     * @return 文本框实例
     */
    TextField createTextField();
}

/**
 * Windows风格按钮：实现按钮接口
 */
class WindowsButton implements Button {
    @Override
    public void paint() {
        System.out.println("绘制Windows风格按钮");
    }
}

/**
 * Windows风格文本框：实现文本框接口
 */
class WindowsTextField implements TextField {
    @Override
    public void paint() {
        System.out.println("绘制Windows风格文本框");
    }
}

/**
 * Mac风格按钮：实现按钮接口
 */
class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("绘制Mac风格按钮");
    }
}

/**
 * Mac风格文本框：实现文本框接口
 */
class MacTextField implements TextField {
    @Override
    public void paint() {
        System.out.println("绘制Mac风格文本框");
    }
}

/**
 * Windows UI工厂：实现UI工厂接口
 */
class WindowsUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }
    
    @Override
    public TextField createTextField() {
        return new WindowsTextField();
    }
}

/**
 * Mac UI工厂：实现UI工厂接口
 */
class MacUIFactory implements UIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }
    
    @Override
    public TextField createTextField() {
        return new MacTextField();
    }
}

/**
 * UI组件工厂示例：使用抽象工厂模式创建不同风格的UI组件
 */
public class UIFactoryTest {
    public static void main(String[] args) {
        // 创建Windows风格的UI组件
        System.out.println("=== 创建Windows风格的UI组件 ===");
        UIFactory windowsFactory = new WindowsUIFactory();
        Button windowsButton = windowsFactory.createButton();
        TextField windowsTextField = windowsFactory.createTextField();
        windowsButton.paint();
        windowsTextField.paint();
        
        // 创建Mac风格的UI组件
        System.out.println("\n=== 创建Mac风格的UI组件 ===");
        UIFactory macFactory = new MacUIFactory();
        Button macButton = macFactory.createButton();
        TextField macTextField = macFactory.createTextField();
        macButton.paint();
        macTextField.paint();
    }
}