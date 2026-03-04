package com.learn.ml.designpatterns.examples;

/**
 * 日志记录器接口：定义日志记录的方法
 */
interface Logger {
    /**
     * 记录信息日志
     * @param message 日志消息
     */
    void info(String message);
    
    /**
     * 记录错误日志
     * @param message 日志消息
     */
    void error(String message);
}

/**
 * 控制台日志记录器：实现日志记录器接口
 */
class ConsoleLogger implements Logger {
    @Override
    public void info(String message) {
        System.out.println("[INFO] " + message);
    }
    
    @Override
    public void error(String message) {
        System.out.println("[ERROR] " + message);
    }
}

/**
 * 文件日志记录器：实现日志记录器接口
 */
class FileLogger implements Logger {
    private String fileName;
    
    public FileLogger(String fileName) {
        this.fileName = fileName;
    }
    
    @Override
    public void info(String message) {
        System.out.println("[INFO] 写入文件 " + fileName + ": " + message);
    }
    
    @Override
    public void error(String message) {
        System.out.println("[ERROR] 写入文件 " + fileName + ": " + message);
    }
}

/**
 * 数据库日志记录器：实现日志记录器接口
 */
class DatabaseLogger implements Logger {
    private String connectionString;
    
    public DatabaseLogger(String connectionString) {
        this.connectionString = connectionString;
    }
    
    @Override
    public void info(String message) {
        System.out.println("[INFO] 写入数据库 " + connectionString + ": " + message);
    }
    
    @Override
    public void error(String message) {
        System.out.println("[ERROR] 写入数据库 " + connectionString + ": " + message);
    }
}

/**
 * 日志记录器工厂接口：定义创建日志记录器的方法
 */
interface LoggerFactory {
    /**
     * 创建日志记录器
     * @return 日志记录器实例
     */
    Logger createLogger();
}

/**
 * 控制台日志记录器工厂：实现日志记录器工厂接口
 */
class ConsoleLoggerFactory implements LoggerFactory {
    @Override
    public Logger createLogger() {
        return new ConsoleLogger();
    }
}

/**
 * 文件日志记录器工厂：实现日志记录器工厂接口
 */
class FileLoggerFactory implements LoggerFactory {
    private String fileName;
    
    public FileLoggerFactory(String fileName) {
        this.fileName = fileName;
    }
    
    @Override
    public Logger createLogger() {
        return new FileLogger(fileName);
    }
}

/**
 * 数据库日志记录器工厂：实现日志记录器工厂接口
 */
class DatabaseLoggerFactory implements LoggerFactory {
    private String connectionString;
    
    public DatabaseLoggerFactory(String connectionString) {
        this.connectionString = connectionString;
    }
    
    @Override
    public Logger createLogger() {
        return new DatabaseLogger(connectionString);
    }
}

/**
 * 日志记录器系统示例：使用工厂方法模式创建不同类型的日志记录器
 */
public class LoggerFactoryTest {
    public static void main(String[] args) {
        // 创建控制台日志记录器
        System.out.println("=== 使用控制台日志记录器 ===");
        LoggerFactory consoleFactory = new ConsoleLoggerFactory();
        Logger consoleLogger = consoleFactory.createLogger();
        consoleLogger.info("这是一条信息日志");
        consoleLogger.error("这是一条错误日志");
        
        // 创建文件日志记录器
        System.out.println("\n=== 使用文件日志记录器 ===");
        LoggerFactory fileFactory = new FileLoggerFactory("app.log");
        Logger fileLogger = fileFactory.createLogger();
        fileLogger.info("这是一条信息日志");
        fileLogger.error("这是一条错误日志");
        
        // 创建数据库日志记录器
        System.out.println("\n=== 使用数据库日志记录器 ===");
        LoggerFactory dbFactory = new DatabaseLoggerFactory("jdbc:mysql://localhost:3306/logs");
        Logger dbLogger = dbFactory.createLogger();
        dbLogger.info("这是一条信息日志");
        dbLogger.error("这是一条错误日志");
    }
}