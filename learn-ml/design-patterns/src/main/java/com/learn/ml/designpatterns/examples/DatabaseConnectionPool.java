package com.learn.ml.designpatterns.examples;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据库连接池示例：使用单例模式确保整个应用只有一个连接池实例
 */
public class DatabaseConnectionPool {
    // 静态变量，存储唯一的连接池实例
    private static DatabaseConnectionPool instance;
    // 连接池
    private List<Connection> connections;
    // 最大连接数
    private static final int MAX_CONNECTIONS = 10;
    
    /**
     * 私有构造函数：初始化连接池
     */
    private DatabaseConnectionPool() {
        connections = new ArrayList<>();
        // 初始化连接池，创建一些连接
        for (int i = 0; i < MAX_CONNECTIONS; i++) {
            connections.add(new Connection("Connection-" + (i + 1)));
        }
        System.out.println("数据库连接池初始化完成，创建了 " + MAX_CONNECTIONS + " 个连接");
    }
    
    /**
     * 获取连接池实例的静态方法
     * @return 唯一的连接池实例
     */
    public static synchronized DatabaseConnectionPool getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionPool();
        }
        return instance;
    }
    
    /**
     * 获取连接
     * @return 可用的数据库连接
     */
    public synchronized Connection getConnection() {
        if (connections.isEmpty()) {
            System.out.println("连接池为空，创建新连接");
            return new Connection("New-Connection-");
        }
        Connection connection = connections.remove(0);
        System.out.println("获取连接: " + connection.getName());
        return connection;
    }
    
    /**
     * 归还连接
     * @param connection 要归还的连接
     */
    public synchronized void returnConnection(Connection connection) {
        if (connections.size() < MAX_CONNECTIONS) {
            connections.add(connection);
            System.out.println("归还连接: " + connection.getName());
        } else {
            System.out.println("连接池已满，关闭连接: " + connection.getName());
        }
    }
    
    /**
     * 连接类
     */
    static class Connection {
        private String name;
        
        public Connection(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
        
        public void execute(String sql) {
            System.out.println("执行SQL: " + sql + " (使用连接: " + name + ")");
        }
    }
    
    /**
     * 测试方法
     */
    public static void main(String[] args) {
        // 获取连接池实例
        DatabaseConnectionPool pool1 = DatabaseConnectionPool.getInstance();
        DatabaseConnectionPool pool2 = DatabaseConnectionPool.getInstance();
        
        // 验证是否是同一个实例
        System.out.println("pool1 和 pool2 是否是同一个实例: " + (pool1 == pool2));
        
        // 使用连接
        Connection conn1 = pool1.getConnection();
        conn1.execute("SELECT * FROM users");
        
        Connection conn2 = pool1.getConnection();
        conn2.execute("INSERT INTO users VALUES (1, 'John')");
        
        // 归还连接
        pool1.returnConnection(conn1);
        pool1.returnConnection(conn2);
    }
}