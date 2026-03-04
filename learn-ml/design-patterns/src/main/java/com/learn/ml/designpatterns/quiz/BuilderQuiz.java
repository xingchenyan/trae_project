package com.learn.ml.designpatterns.quiz;

/**
 * 建造者模式测验题
 */
public class BuilderQuiz {
    
    /**
     * 题目1：实现一个披萨建造者
     * 
     * 要求：
     * 1. 创建一个披萨类Pizza，包含面团、酱料、 cheese、配料等属性
     * 2. 创建一个披萨建造者接口PizzaBuilder
     * 3. 实现两种具体建造者：MargheritaPizzaBuilder和PepperoniPizzaBuilder
     * 4. 创建一个披萨指挥者PizzaDirector
     * 5. 测试不同建造者构建不同类型的披萨
     * 
     * 提示：建造者接口应包含构建各个部分的方法和获取结果的方法
     */
    
    /**
     * 题目2：实现一个汽车建造者
     * 
     * 要求：
     * 1. 创建一个汽车类Car，包含发动机、变速箱、底盘、车身等属性
     * 2. 创建一个汽车建造者接口CarBuilder
     * 3. 实现两种具体建造者：SportsCarBuilder和SUVBuilder
     * 4. 创建一个汽车指挥者CarDirector
     * 5. 测试不同建造者构建不同类型的汽车
     * 
     * 提示：建造者接口应包含构建各个部分的方法和获取结果的方法
     */
    
    // 答案示例
    /*
    // 题目1答案：披萨建造者
    class Pizza {
        private String dough;
        private String sauce;
        private String cheese;
        private String toppings;
        
        public void setDough(String dough) {
            this.dough = dough;
        }
        
        public void setSauce(String sauce) {
            this.sauce = sauce;
        }
        
        public void setCheese(String cheese) {
            this.cheese = cheese;
        }
        
        public void setToppings(String toppings) {
            this.toppings = toppings;
        }
        
        public void show() {
            System.out.println("披萨配置：");
            System.out.println("面团：" + dough);
            System.out.println("酱料：" + sauce);
            System.out.println("奶酪：" + cheese);
            System.out.println("配料：" + toppings);
        }
    }
    
    interface PizzaBuilder {
        void buildDough();
        void buildSauce();
        void buildCheese();
        void buildToppings();
        Pizza getResult();
    }
    
    class MargheritaPizzaBuilder implements PizzaBuilder {
        private Pizza pizza = new Pizza();
        
        @Override
        public void buildDough() {
            pizza.setDough("薄饼");
        }
        
        @Override
        public void buildSauce() {
            pizza.setSauce("番茄酱");
        }
        
        @Override
        public void buildCheese() {
            pizza.setCheese("马苏里拉奶酪");
        }
        
        @Override
        public void buildToppings() {
            pizza.setToppings("罗勒叶");
        }
        
        @Override
        public Pizza getResult() {
            return pizza;
        }
    }
    
    class PepperoniPizzaBuilder implements PizzaBuilder {
        private Pizza pizza = new Pizza();
        
        @Override
        public void buildDough() {
            pizza.setDough("厚饼");
        }
        
        @Override
        public void buildSauce() {
            pizza.setSauce("番茄酱");
        }
        
        @Override
        public void buildCheese() {
            pizza.setCheese("马苏里拉奶酪");
        }
        
        @Override
        public void buildToppings() {
            pizza.setToppings("意大利辣香肠");
        }
        
        @Override
        public Pizza getResult() {
            return pizza;
        }
    }
    
    class PizzaDirector {
        public void construct(PizzaBuilder builder) {
            builder.buildDough();
            builder.buildSauce();
            builder.buildCheese();
            builder.buildToppings();
        }
    }
    
    // 题目2答案：汽车建造者
    class Car {
        private String engine;
        private String transmission;
        private String chassis;
        private String body;
        
        public void setEngine(String engine) {
            this.engine = engine;
        }
        
        public void setTransmission(String transmission) {
            this.transmission = transmission;
        }
        
        public void setChassis(String chassis) {
            this.chassis = chassis;
        }
        
        public void setBody(String body) {
            this.body = body;
        }
        
        public void show() {
            System.out.println("汽车配置：");
            System.out.println("发动机：" + engine);
            System.out.println("变速箱：" + transmission);
            System.out.println("底盘：" + chassis);
            System.out.println("车身：" + body);
        }
    }
    
    interface CarBuilder {
        void buildEngine();
        void buildTransmission();
        void buildChassis();
        void buildBody();
        Car getResult();
    }
    
    class SportsCarBuilder implements CarBuilder {
        private Car car = new Car();
        
        @Override
        public void buildEngine() {
            car.setEngine("V8发动机");
        }
        
        @Override
        public void buildTransmission() {
            car.setTransmission("7速双离合变速箱");
        }
        
        @Override
        public void buildChassis() {
            car.setChassis("运动底盘");
        }
        
        @Override
        public void buildBody() {
            car.setBody("流线型车身");
        }
        
        @Override
        public Car getResult() {
            return car;
        }
    }
    
    class SUVBuilder implements CarBuilder {
        private Car car = new Car();
        
        @Override
        public void buildEngine() {
            car.setEngine("V6发动机");
        }
        
        @Override
        public void buildTransmission() {
            car.setTransmission("8速自动变速箱");
        }
        
        @Override
        public void buildChassis() {
            car.setChassis("越野底盘");
        }
        
        @Override
        public void buildBody() {
            car.setBody("SUV车身");
        }
        
        @Override
        public Car getResult() {
            return car;
        }
    }
    
    class CarDirector {
        public void construct(CarBuilder builder) {
            builder.buildEngine();
            builder.buildTransmission();
            builder.buildChassis();
            builder.buildBody();
        }
    }
    */
}