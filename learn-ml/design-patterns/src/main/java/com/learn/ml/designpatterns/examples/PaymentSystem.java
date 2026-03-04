package com.learn.ml.designpatterns.examples;

/**
 * 支付策略接口：定义支付方法
 */
interface PaymentStrategy {
    /**
     * 支付方法
     * @param amount 支付金额
     */
    void pay(double amount);
}

/**
 * 支付宝支付策略
 */
class AlipayStrategy implements PaymentStrategy {
    private String account;
    
    public AlipayStrategy(String account) {
        this.account = account;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("使用支付宝支付: " + amount + " 元，账号: " + account);
    }
}

/**
 * 微信支付策略
 */
class WeChatPayStrategy implements PaymentStrategy {
    private String openId;
    
    public WeChatPayStrategy(String openId) {
        this.openId = openId;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("使用微信支付: " + amount + " 元，OpenID: " + openId);
    }
}

/**
 * 信用卡支付策略
 */
class CreditCardStrategy implements PaymentStrategy {
    private String cardNumber;
    private String cvv;
    private String expiryDate;
    
    public CreditCardStrategy(String cardNumber, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("使用信用卡支付: " + amount + " 元，卡号: " + cardNumber);
    }
}

/**
 * 购物车类：使用支付策略
 */
class ShoppingCart {
    private double totalAmount = 0;
    private PaymentStrategy paymentStrategy;
    
    /**
     * 添加商品到购物车
     * @param price 商品价格
     */
    public void addItem(double price) {
        totalAmount += price;
        System.out.println("添加商品，价格: " + price + " 元，当前总额: " + totalAmount + " 元");
    }
    
    /**
     * 设置支付策略
     * @param paymentStrategy 支付策略
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    /**
     * 结账
     */
    public void checkout() {
        if (paymentStrategy == null) {
            System.out.println("请选择支付方式");
            return;
        }
        System.out.println("购物车总额: " + totalAmount + " 元");
        paymentStrategy.pay(totalAmount);
        System.out.println("支付成功！");
    }
}

/**
 * 支付系统示例：使用策略模式实现不同支付方式的切换
 */
public class PaymentSystem {
    public static void main(String[] args) {
        // 创建购物车
        ShoppingCart cart = new ShoppingCart();
        
        // 添加商品
        cart.addItem(100.0);
        cart.addItem(50.0);
        cart.addItem(30.0);
        
        // 使用支付宝支付
        System.out.println("\n=== 使用支付宝支付 ===");
        cart.setPaymentStrategy(new AlipayStrategy("user@example.com"));
        cart.checkout();
        
        // 重置购物车（模拟新的购物）
        cart = new ShoppingCart();
        cart.addItem(200.0);
        
        // 使用微信支付
        System.out.println("\n=== 使用微信支付 ===");
        cart.setPaymentStrategy(new WeChatPayStrategy("wx1234567890"));
        cart.checkout();
        
        // 重置购物车
        cart = new ShoppingCart();
        cart.addItem(500.0);
        
        // 使用信用卡支付
        System.out.println("\n=== 使用信用卡支付 ===");
        cart.setPaymentStrategy(new CreditCardStrategy("1234-5678-9012-3456", "123", "12/25"));
        cart.checkout();
    }
}