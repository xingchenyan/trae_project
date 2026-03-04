package com.learn.ml.designpatterns.quiz;

import java.util.List;
import java.util.ArrayList;

/**
 * 观察者模式测验题
 */
public class ObserverQuiz {
    
    /**
     * 题目1：实现一个温度监控系统
     * 
     * 要求：
     * 1. 创建一个温度传感器类TemperatureSensor（主题）
     * 2. 创建一个温度显示接口TemperatureDisplay（观察者）
     * 3. 实现两种具体温度显示器：数字显示器(DigitalDisplay)和图形显示器(GraphDisplay)
     * 4. 当温度传感器的温度变化时，所有显示器都应收到通知并更新显示
     * 
     * 提示：主题应包含注册、移除和通知观察者的方法
     */
    
    /**
     * 题目2：实现一个股票价格监控系统
     * 
     * 要求：
     * 1. 创建一个股票类Stock（主题）
     * 2. 创建一个股票观察者接口StockObserver（观察者）
     * 3. 实现两种具体观察者：投资者(Investor)和分析师(Analyst)
     * 4. 当股票价格变化时，所有观察者都应收到通知
     * 
     * 提示：股票类应包含价格属性，当价格变化时通知观察者
     */
    
    // 答案示例
    /*
    // 题目1答案：温度监控系统
    interface TemperatureDisplay {
        void update(double temperature);
    }
    
    class TemperatureSensor {
        private List<TemperatureDisplay> displays;
        private double temperature;
        
        public TemperatureSensor() {
            displays = new ArrayList<>();
        }
        
        public void addDisplay(TemperatureDisplay display) {
            displays.add(display);
        }
        
        public void removeDisplay(TemperatureDisplay display) {
            displays.remove(display);
        }
        
        public void setTemperature(double temperature) {
            this.temperature = temperature;
            notifyDisplays();
        }
        
        private void notifyDisplays() {
            for (TemperatureDisplay display : displays) {
                display.update(temperature);
            }
        }
    }
    
    class DigitalDisplay implements TemperatureDisplay {
        @Override
        public void update(double temperature) {
            System.out.println("数字显示器：当前温度 " + temperature + "°C");
        }
    }
    
    class GraphDisplay implements TemperatureDisplay {
        @Override
        public void update(double temperature) {
            System.out.println("图形显示器：绘制温度图表，当前温度 " + temperature + "°C");
        }
    }
    
    // 题目2答案：股票价格监控系统
    interface StockObserver {
        void update(String stockName, double price);
    }
    
    class Stock {
        private String name;
        private double price;
        private List<StockObserver> observers;
        
        public Stock(String name, double price) {
            this.name = name;
            this.price = price;
            observers = new ArrayList<>();
        }
        
        public void addObserver(StockObserver observer) {
            observers.add(observer);
        }
        
        public void removeObserver(StockObserver observer) {
            observers.remove(observer);
        }
        
        public void setPrice(double price) {
            this.price = price;
            notifyObservers();
        }
        
        private void notifyObservers() {
            for (StockObserver observer : observers) {
                observer.update(name, price);
            }
        }
    }
    
    class Investor implements StockObserver {
        private String name;
        
        public Investor(String name) {
            this.name = name;
        }
        
        @Override
        public void update(String stockName, double price) {
            System.out.println(name + "：股票 " + stockName + " 价格变为 " + price);
        }
    }
    
    class Analyst implements StockObserver {
        @Override
        public void update(String stockName, double price) {
            System.out.println("分析师：分析股票 " + stockName + "，当前价格 " + price);
        }
    }
    */
}