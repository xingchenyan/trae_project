package com.learn.ml.designpatterns.examples;

/**
 * 目标接口：定义客户端期望的电源接口
 */
interface PowerSocket {
    /**
     * 提供电力
     * @return 电压值
     */
    int providePower();
}

/**
 * 适配者类：需要被适配的外国电源
 */
class ForeignPowerSocket {
    /**
     * 提供外国电压
     * @return 外国电压值
     */
    public int provideForeignPower() {
        return 110; // 美国电压
    }
}

/**
 * 适配器类：将外国电源适配为本地电源
 */
class PowerAdapter implements PowerSocket {
    private ForeignPowerSocket foreignSocket;
    
    public PowerAdapter(ForeignPowerSocket foreignSocket) {
        this.foreignSocket = foreignSocket;
    }
    
    @Override
    public int providePower() {
        // 获取外国电压
        int foreignVoltage = foreignSocket.provideForeignPower();
        // 转换为本地电压
        int localVoltage = convertVoltage(foreignVoltage);
        System.out.println("将 " + foreignVoltage + "V 转换为 " + localVoltage + "V");
        return localVoltage;
    }
    
    /**
     * 电压转换方法
     * @param voltage 输入电压
     * @return 转换后的电压
     */
    private int convertVoltage(int voltage) {
        // 模拟电压转换
        return voltage * 2; // 110V -> 220V
    }
}

/**
 * 本地电源：实现目标接口的本地电源
 */
class LocalPowerSocket implements PowerSocket {
    @Override
    public int providePower() {
        System.out.println("提供本地 220V 电压");
        return 220;
    }
}

/**
 * 电器类：使用电源的设备
 */
class ElectricalAppliance {
    private PowerSocket socket;
    
    public ElectricalAppliance(PowerSocket socket) {
        this.socket = socket;
    }
    
    /**
     * 使用电器
     */
    public void use() {
        int voltage = socket.providePower();
        if (voltage == 220) {
            System.out.println("电器正常工作");
        } else {
            System.out.println("电压不匹配，电器无法工作");
        }
    }
}

/**
 * 电源适配器示例：使用适配器模式将外国电源适配为本地电源
 */
public class PowerAdapterTest {
    public static void main(String[] args) {
        // 使用本地电源
        System.out.println("=== 使用本地电源 ===");
        PowerSocket localSocket = new LocalPowerSocket();
        ElectricalAppliance appliance1 = new ElectricalAppliance(localSocket);
        appliance1.use();
        
        // 使用外国电源（需要适配器）
        System.out.println("\n=== 使用外国电源（通过适配器）===");
        ForeignPowerSocket foreignSocket = new ForeignPowerSocket();
        PowerSocket adapter = new PowerAdapter(foreignSocket);
        ElectricalAppliance appliance2 = new ElectricalAppliance(adapter);
        appliance2.use();
    }
}