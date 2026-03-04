package com.learn.ml.designpatterns.examples;

import java.util.ArrayList;
import java.util.List;

/**
 * 观察者接口：定义订阅者的更新方法
 */
interface Subscriber {
    /**
     * 接收新闻的方法
     * @param news 新闻内容
     */
    void receiveNews(String news);
}

/**
 * 主题接口：定义新闻发布者的接口
 */
interface NewsPublisher {
    /**
     * 订阅新闻
     * @param subscriber 订阅者
     */
    void subscribe(Subscriber subscriber);
    
    /**
     * 取消订阅
     * @param subscriber 订阅者
     */
    void unsubscribe(Subscriber subscriber);
    
    /**
     * 发布新闻
     * @param news 新闻内容
     */
    void publishNews(String news);
}

/**
 * 具体新闻发布者：实现新闻发布接口
 */
class NewsAgency implements NewsPublisher {
    // 存储订阅者列表
    private List<Subscriber> subscribers;
    // 当前新闻
    private String latestNews;
    
    public NewsAgency() {
        subscribers = new ArrayList<>();
    }
    
    @Override
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println("新订阅者加入: " + subscriber.getClass().getSimpleName());
    }
    
    @Override
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println("订阅者取消订阅: " + subscriber.getClass().getSimpleName());
    }
    
    @Override
    public void publishNews(String news) {
        this.latestNews = news;
        System.out.println("发布新闻: " + news);
        // 通知所有订阅者
        notifySubscribers();
    }
    
    /**
     * 通知所有订阅者
     */
    private void notifySubscribers() {
        for (Subscriber subscriber : subscribers) {
            subscriber.receiveNews(latestNews);
        }
    }
}

/**
 * 具体订阅者：报纸订阅者
 */
class NewspaperSubscriber implements Subscriber {
    private String name;
    
    public NewspaperSubscriber(String name) {
        this.name = name;
    }
    
    @Override
    public void receiveNews(String news) {
        System.out.println(name + " (报纸) 收到新闻: " + news);
    }
}

/**
 * 具体订阅者：电视订阅者
 */
class TVSubscriber implements Subscriber {
    private String channel;
    
    public TVSubscriber(String channel) {
        this.channel = channel;
    }
    
    @Override
    public void receiveNews(String news) {
        System.out.println(channel + " (电视) 收到新闻: " + news);
    }
}

/**
 * 具体订阅者：网站订阅者
 */
class WebsiteSubscriber implements Subscriber {
    private String website;
    
    public WebsiteSubscriber(String website) {
        this.website = website;
    }
    
    @Override
    public void receiveNews(String news) {
        System.out.println(website + " (网站) 收到新闻: " + news);
    }
}

/**
 * 新闻系统示例：使用观察者模式实现新闻发布和订阅
 */
public class NewsSystem {
    public static void main(String[] args) {
        // 创建新闻 agency
        NewsAgency newsAgency = new NewsAgency();
        
        // 创建订阅者
        Subscriber newspaper = new NewspaperSubscriber("人民日报");
        Subscriber tv = new TVSubscriber("中央电视台");
        Subscriber website = new WebsiteSubscriber("新浪网");
        
        // 订阅新闻
        newsAgency.subscribe(newspaper);
        newsAgency.subscribe(tv);
        newsAgency.subscribe(website);
        
        // 发布新闻
        System.out.println("\n=== 发布第一条新闻 ===");
        newsAgency.publishNews("新冠疫情最新消息：全国新增确诊病例10例");
        
        // 取消订阅
        System.out.println("\n=== 取消报纸订阅 ===");
        newsAgency.unsubscribe(newspaper);
        
        // 再次发布新闻
        System.out.println("\n=== 发布第二条新闻 ===");
        newsAgency.publishNews("经济数据：第三季度GDP增长5.2%");
        
        // 新增订阅者
        System.out.println("\n=== 新增手机订阅 ===");
        Subscriber mobile = new MobileSubscriber("手机用户");
        newsAgency.subscribe(mobile);
        
        // 再次发布新闻
        System.out.println("\n=== 发布第三条新闻 ===");
        newsAgency.publishNews("科技新闻：我国成功发射新一代通信卫星");
    }
    
    /**
     * 手机订阅者：额外的订阅者类型
     */
    static class MobileSubscriber implements Subscriber {
        private String name;
        
        public MobileSubscriber(String name) {
            this.name = name;
        }
        
        @Override
        public void receiveNews(String news) {
            System.out.println(name + " (手机) 收到新闻: " + news);
        }
    }
}