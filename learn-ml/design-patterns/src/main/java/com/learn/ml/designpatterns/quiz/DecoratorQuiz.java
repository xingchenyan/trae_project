package com.learn.ml.designpatterns.quiz;

/**
 * 装饰器模式测验题
 */
public class DecoratorQuiz {
    
    /**
     * 题目1：实现一个文本编辑器装饰器
     * 
     * 要求：
     * 1. 创建一个文本编辑器接口TextEditor
     * 2. 实现一个基础文本编辑器BasicTextEditor
     * 3. 创建一个装饰器抽象类TextDecorator
     * 4. 实现两种具体装饰器：SpellCheckerDecorator和AutoSaveDecorator
     * 5. 测试不同装饰器组合的使用
     * 
     * 提示：文本编辑器接口应包含一个edit方法，接收文本内容
     */
    
    /**
     * 题目2：实现一个咖啡装饰器
     * 
     * 要求：
     * 1. 创建一个咖啡接口Coffee
     * 2. 实现两种基础咖啡：Espresso和Americano
     * 3. 创建一个装饰器抽象类CoffeeDecorator
     * 4. 实现三种具体装饰器：MilkDecorator、SugarDecorator和CreamDecorator
     * 5. 测试不同装饰器组合的使用
     * 
     * 提示：咖啡接口应包含一个getDescription方法和一个cost方法
     */
    
    // 答案示例
    /*
    // 题目1答案：文本编辑器装饰器
    interface TextEditor {
        void edit(String text);
    }
    
    class BasicTextEditor implements TextEditor {
        @Override
        public void edit(String text) {
            System.out.println("编辑文本: " + text);
        }
    }
    
    abstract class TextDecorator implements TextEditor {
        protected TextEditor editor;
        
        public TextDecorator(TextEditor editor) {
            this.editor = editor;
        }
        
        @Override
        public void edit(String text) {
            editor.edit(text);
        }
    }
    
    class SpellCheckerDecorator extends TextDecorator {
        public SpellCheckerDecorator(TextEditor editor) {
            super(editor);
        }
        
        @Override
        public void edit(String text) {
            super.edit(text);
            checkSpelling(text);
        }
        
        private void checkSpelling(String text) {
            System.out.println("检查拼写: " + text);
        }
    }
    
    class AutoSaveDecorator extends TextDecorator {
        public AutoSaveDecorator(TextEditor editor) {
            super(editor);
        }
        
        @Override
        public void edit(String text) {
            super.edit(text);
            autoSave(text);
        }
        
        private void autoSave(String text) {
            System.out.println("自动保存: " + text);
        }
    }
    
    // 题目2答案：咖啡装饰器
    interface Coffee {
        String getDescription();
        double cost();
    }
    
    class Espresso implements Coffee {
        @Override
        public String getDescription() {
            return "浓缩咖啡";
        }
        
        @Override
        public double cost() {
            return 2.00;
        }
    }
    
    class Americano implements Coffee {
        @Override
        public String getDescription() {
            return "美式咖啡";
        }
        
        @Override
        public double cost() {
            return 1.50;
        }
    }
    
    abstract class CoffeeDecorator implements Coffee {
        protected Coffee coffee;
        
        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription();
        }
        
        @Override
        public double cost() {
            return coffee.cost();
        }
    }
    
    class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", 牛奶";
        }
        
        @Override
        public double cost() {
            return coffee.cost() + 0.50;
        }
    }
    
    class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", 糖";
        }
        
        @Override
        public double cost() {
            return coffee.cost() + 0.20;
        }
    }
    
    class CreamDecorator extends CoffeeDecorator {
        public CreamDecorator(Coffee coffee) {
            super(coffee);
        }
        
        @Override
        public String getDescription() {
            return coffee.getDescription() + ", 奶油";
        }
        
        @Override
        public double cost() {
            return coffee.cost() + 0.80;
        }
    }
    */
}