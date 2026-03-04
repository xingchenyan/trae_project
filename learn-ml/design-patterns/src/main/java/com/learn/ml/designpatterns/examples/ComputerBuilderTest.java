package com.learn.ml.designpatterns.examples;

/**
 * 电脑类：表示被构建的复杂对象
 */
class Computer {
    private String cpu;
    private String memory;
    private String hardDisk;
    private String graphicsCard;
    private String monitor;
    
    public void setCpu(String cpu) {
        this.cpu = cpu;
    }
    
    public void setMemory(String memory) {
        this.memory = memory;
    }
    
    public void setHardDisk(String hardDisk) {
        this.hardDisk = hardDisk;
    }
    
    public void setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
    }
    
    public void setMonitor(String monitor) {
        this.monitor = monitor;
    }
    
    public void show() {
        System.out.println("电脑配置:");
        System.out.println("CPU: " + cpu);
        System.out.println("内存: " + memory);
        System.out.println("硬盘: " + hardDisk);
        System.out.println("显卡: " + graphicsCard);
        System.out.println("显示器: " + monitor);
    }
}

/**
 * 电脑建造者接口：定义构建电脑各个部分的方法
 */
interface ComputerBuilder {
    void buildCpu();
    void buildMemory();
    void buildHardDisk();
    void buildGraphicsCard();
    void buildMonitor();
    Computer getResult();
}

/**
 * 游戏电脑建造者：实现电脑建造者接口
 */
class GamingComputerBuilder implements ComputerBuilder {
    private Computer computer = new Computer();
    
    @Override
    public void buildCpu() {
        computer.setCpu("Intel Core i9-13900K");
    }
    
    @Override
    public void buildMemory() {
        computer.setMemory("32GB DDR5 6000MHz");
    }
    
    @Override
    public void buildHardDisk() {
        computer.setHardDisk("1TB NVMe SSD");
    }
    
    @Override
    public void buildGraphicsCard() {
        computer.setGraphicsCard("NVIDIA RTX 4090");
    }
    
    @Override
    public void buildMonitor() {
        computer.setMonitor("27英寸 4K 144Hz");
    }
    
    @Override
    public Computer getResult() {
        return computer;
    }
}

/**
 * 办公电脑建造者：实现电脑建造者接口
 */
class OfficeComputerBuilder implements ComputerBuilder {
    private Computer computer = new Computer();
    
    @Override
    public void buildCpu() {
        computer.setCpu("Intel Core i5-13500");
    }
    
    @Override
    public void buildMemory() {
        computer.setMemory("16GB DDR4 3200MHz");
    }
    
    @Override
    public void buildHardDisk() {
        computer.setHardDisk("512GB SSD");
    }
    
    @Override
    public void buildGraphicsCard() {
        computer.setGraphicsCard("集成显卡");
    }
    
    @Override
    public void buildMonitor() {
        computer.setMonitor("24英寸 1080p 60Hz");
    }
    
    @Override
    public Computer getResult() {
        return computer;
    }
}

/**
 * 电脑指挥者：指导建造过程
 */
class ComputerDirector {
    public void construct(ComputerBuilder builder) {
        builder.buildCpu();
        builder.buildMemory();
        builder.buildHardDisk();
        builder.buildGraphicsCard();
        builder.buildMonitor();
    }
}

/**
 * 电脑构建器示例：使用建造者模式构建不同配置的电脑
 */
public class ComputerBuilderTest {
    public static void main(String[] args) {
        // 创建指挥者
        ComputerDirector director = new ComputerDirector();
        
        // 构建游戏电脑
        System.out.println("=== 构建游戏电脑 ===");
        ComputerBuilder gamingBuilder = new GamingComputerBuilder();
        director.construct(gamingBuilder);
        Computer gamingComputer = gamingBuilder.getResult();
        gamingComputer.show();
        
        // 构建办公电脑
        System.out.println("\n=== 构建办公电脑 ===");
        ComputerBuilder officeBuilder = new OfficeComputerBuilder();
        director.construct(officeBuilder);
        Computer officeComputer = officeBuilder.getResult();
        officeComputer.show();
    }
}