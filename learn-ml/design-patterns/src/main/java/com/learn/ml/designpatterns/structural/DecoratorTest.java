package com.learn.ml.designpatterns.structural;

/**
 * 组件接口：定义对象的接口
 */
interface Component {
    /**
     * 操作方法
     */
    void operation();
}

/**
 * 具体组件：实现组件接口的具体对象
 */
class ConcreteComponent implements Component {
    @Override
    public void operation() {
        System.out.println("ConcreteComponent operation");
    }
}

/**
 * 装饰器抽象类：实现组件接口，并持有组件对象
 */
abstract class Decorator implements Component {
    // 持有组件对象
    protected Component component;
    
    /**
     * 构造方法：传入组件对象
     * @param component 组件对象
     */
    public Decorator(Component component) {
        this.component = component;
    }
    
    @Override
    public void operation() {
        // 调用被装饰对象的操作
        component.operation();
    }
}

/**
 * 具体装饰器A：添加额外的功能
 */
class ConcreteDecoratorA extends Decorator {
    /**
     * 构造方法：传入组件对象
     * @param component 组件对象
     */
    public ConcreteDecoratorA(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        // 先调用父类的操作（即被装饰对象的操作）
        super.operation();
        // 添加额外的行为
        addBehavior();
    }
    
    /**
     * 额外的行为
     */
    private void addBehavior() {
        System.out.println("ConcreteDecoratorA added behavior");
    }
}

/**
 * 具体装饰器B：添加不同的额外功能
 */
class ConcreteDecoratorB extends Decorator {
    /**
     * 构造方法：传入组件对象
     * @param component 组件对象
     */
    public ConcreteDecoratorB(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        // 先调用父类的操作（即被装饰对象的操作）
        super.operation();
        // 添加额外的行为
        addBehavior();
    }
    
    /**
     * 额外的行为
     */
    private void addBehavior() {
        System.out.println("ConcreteDecoratorB added behavior");
    }
}

/**
 * 装饰器模式测试类
 * 装饰器模式：动态地给一个对象添加一些额外的职责
 */
public class DecoratorTest {
    public static void main(String[] args) {
        // 创建具体组件
        Component component = new ConcreteComponent();
        // 用装饰器A装饰组件
        Component decoratorA = new ConcreteDecoratorA(component);
        // 用装饰器B装饰已经被装饰过的组件
        Component decoratorB = new ConcreteDecoratorB(decoratorA);
        // 调用装饰后的组件的操作
        decoratorB.operation();
    }
}