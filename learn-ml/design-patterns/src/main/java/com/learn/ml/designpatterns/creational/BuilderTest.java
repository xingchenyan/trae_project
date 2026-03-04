package com.learn.ml.designpatterns.creational;

/**
 * 产品类：表示被构建的复杂对象
 */
class Product {
    // 产品的各个部分
    private String partA;
    private String partB;
    private String partC;
    
    /**
     * 设置部件A
     * @param partA 部件A
     */
    public void setPartA(String partA) {
        this.partA = partA;
    }
    
    /**
     * 设置部件B
     * @param partB 部件B
     */
    public void setPartB(String partB) {
        this.partB = partB;
    }
    
    /**
     * 设置部件C
     * @param partC 部件C
     */
    public void setPartC(String partC) {
        this.partC = partC;
    }
    
    /**
     * 展示产品的各个部分
     */
    public void show() {
        System.out.println("Product parts: " + partA + ", " + partB + ", " + partC);
    }
}

/**
 * 建造者接口：定义构建产品各个部分的方法
 */
interface Builder {
    /**
     * 构建部件A
     */
    void buildPartA();
    
    /**
     * 构建部件B
     */
    void buildPartB();
    
    /**
     * 构建部件C
     */
    void buildPartC();
    
    /**
     * 获取构建好的产品
     * @return 产品实例
     */
    Product getResult();
}

/**
 * 具体建造者：实现建造者接口，构建具体产品
 */
class ConcreteBuilder implements Builder {
    // 持有产品实例
    private Product product = new Product();
    
    @Override
    public void buildPartA() {
        product.setPartA("Part A");
    }
    
    @Override
    public void buildPartB() {
        product.setPartB("Part B");
    }
    
    @Override
    public void buildPartC() {
        product.setPartC("Part C");
    }
    
    @Override
    public Product getResult() {
        return product;
    }
}

/**
 * 指挥者：指导建造过程
 */
class Director {
    /**
     * 构建产品
     * @param builder 建造者对象
     */
    public void construct(Builder builder) {
        // 指导建造过程：先构建A，再构建B，最后构建C
        builder.buildPartA();
        builder.buildPartB();
        builder.buildPartC();
    }
}

/**
 * 建造者模式测试类
 * 建造者模式：将一个复杂对象的构建与它的表示分离，使得同样的构建过程可以创建不同的表示
 */
public class BuilderTest {
    public static void main(String[] args) {
        // 创建指挥者
        Director director = new Director();
        // 创建具体建造者
        Builder builder = new ConcreteBuilder();
        // 指挥者指导建造者构建产品
        director.construct(builder);
        // 获取构建好的产品
        Product product = builder.getResult();
        // 展示产品
        product.show();
    }
}