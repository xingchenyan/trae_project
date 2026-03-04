package com.learn.ml.designpatterns.behavioral;

import java.util.ArrayList;
import java.util.List;

/**
 * 观察者接口：定义更新接口
 */
interface Observer {
    /**
     * 更新方法
     * @param message 通知消息
     */
    void update(String message);
}

/**
 * 主题接口：定义主题的接口
 */
interface Subject {
    /**
     * 注册观察者
     * @param observer 观察者对象
     */
    void attach(Observer observer);
    
    /**
     * 移除观察者
     * @param observer 观察者对象
     */
    void detach(Observer observer);
    
    /**
     * 通知所有观察者
     */
    void notifyObservers();
}

/**
 * 具体主题：实现主题接口
 */
class ConcreteSubject implements Subject {
    // 存储观察者列表
    private List<Observer> observers = new ArrayList<>();
    // 主题状态
    private String message;
    
    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers() {
        // 遍历所有观察者，调用它们的更新方法
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
    
    /**
     * 设置消息并通知观察者
     * @param message 消息内容
     */
    public void setMessage(String message) {
        this.message = message;
        // 消息改变时通知所有观察者
        notifyObservers();
    }
}

/**
 * 具体观察者：实现观察者接口
 */
class ConcreteObserver implements Observer {
    // 观察者名称
    private String name;
    
    /**
     * 构造方法：设置观察者名称
     * @param name 观察者名称
     */
    public ConcreteObserver(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

/**
 * 观察者模式测试类
 * 观察者模式：定义对象间的一种一对多依赖关系，当一个对象状态发生变化时，所有依赖它的对象都得到通知并被自动更新
 */
public class ObserverTest {
    public static void main(String[] args) {
        // 创建具体主题
        ConcreteSubject subject = new ConcreteSubject();
        
        // 创建观察者
        Observer observer1 = new ConcreteObserver("Observer 1");
        Observer observer2 = new ConcreteObserver("Observer 2");
        
        // 注册观察者
        subject.attach(observer1);
        subject.attach(observer2);
        
        // 设置消息，触发通知
        subject.setMessage("Hello, observers!");
        
        // 移除一个观察者
        subject.detach(observer1);
        
        // 再次设置消息，只有剩余的观察者会收到通知
        subject.setMessage("Observer 1 has been detached");
    }
}