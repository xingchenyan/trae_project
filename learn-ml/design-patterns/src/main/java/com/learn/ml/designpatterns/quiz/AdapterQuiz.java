package com.learn.ml.designpatterns.quiz;

/**
 * 适配器模式测验题
 */
public class AdapterQuiz {
    
    /**
     * 题目1：实现一个音频播放器适配器
     * 
     * 要求：
     * 1. 创建一个音频播放器接口AudioPlayer
     * 2. 创建一个高级音频播放器接口AdvancedAudioPlayer，支持播放MP3、VLC和MP4格式
     * 3. 实现高级音频播放器的具体类VlcPlayer和Mp4Player
     * 4. 创建一个适配器类MediaAdapter，将高级音频播放器适配到音频播放器接口
     * 5. 创建一个具体音频播放器类AudioPlayer，使用适配器播放不同格式的音频
     * 
     * 提示：音频播放器接口应包含一个play方法，接收音频类型和文件名
     */
    
    /**
     * 题目2：实现一个支付系统适配器
     * 
     * 要求：
     * 1. 创建一个支付接口PaymentSystem
     * 2. 创建一个第三方支付接口ThirdPartyPayment，具有不同的方法签名
     * 3. 实现第三方支付的具体类PayPal和Stripe
     * 4. 创建一个适配器类PaymentAdapter，将第三方支付适配到支付接口
     * 5. 创建一个支付处理器类PaymentProcessor，使用适配器处理不同的支付方式
     * 
     * 提示：支付接口应包含一个pay方法，接收金额作为参数
     */
    
    // 答案示例
    /*
    // 题目1答案：音频播放器适配器
    interface AudioPlayer {
        void play(String audioType, String fileName);
    }
    
    interface AdvancedAudioPlayer {
        void playVlc(String fileName);
        void playMp4(String fileName);
    }
    
    class VlcPlayer implements AdvancedAudioPlayer {
        @Override
        public void playVlc(String fileName) {
            System.out.println("播放VLC文件: " + fileName);
        }
        
        @Override
        public void playMp4(String fileName) {
            // 不支持
        }
    }
    
    class Mp4Player implements AdvancedAudioPlayer {
        @Override
        public void playVlc(String fileName) {
            // 不支持
        }
        
        @Override
        public void playMp4(String fileName) {
            System.out.println("播放MP4文件: " + fileName);
        }
    }
    
    class MediaAdapter implements AudioPlayer {
        private AdvancedAudioPlayer advancedAudioPlayer;
        
        public MediaAdapter(String audioType) {
            if (audioType.equalsIgnoreCase("vlc")) {
                advancedAudioPlayer = new VlcPlayer();
            } else if (audioType.equalsIgnoreCase("mp4")) {
                advancedAudioPlayer = new Mp4Player();
            }
        }
        
        @Override
        public void play(String audioType, String fileName) {
            if (audioType.equalsIgnoreCase("vlc")) {
                advancedAudioPlayer.playVlc(fileName);
            } else if (audioType.equalsIgnoreCase("mp4")) {
                advancedAudioPlayer.playMp4(fileName);
            }
        }
    }
    
    class AudioPlayerImpl implements AudioPlayer {
        private MediaAdapter mediaAdapter;
        
        @Override
        public void play(String audioType, String fileName) {
            if (audioType.equalsIgnoreCase("mp3")) {
                System.out.println("播放MP3文件: " + fileName);
            } else if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
                mediaAdapter = new MediaAdapter(audioType);
                mediaAdapter.play(audioType, fileName);
            } else {
                System.out.println("不支持的音频格式: " + audioType);
            }
        }
    }
    
    // 题目2答案：支付系统适配器
    interface PaymentSystem {
        void pay(double amount);
    }
    
    interface ThirdPartyPayment {
        void processPayment(double amount, String currency);
        void refund(double amount);
    }
    
    class PayPal implements ThirdPartyPayment {
        @Override
        public void processPayment(double amount, String currency) {
            System.out.println("通过PayPal支付: " + amount + " " + currency);
        }
        
        @Override
        public void refund(double amount) {
            System.out.println("通过PayPal退款: " + amount);
        }
    }
    
    class Stripe implements ThirdPartyPayment {
        @Override
        public void processPayment(double amount, String currency) {
            System.out.println("通过Stripe支付: " + amount + " " + currency);
        }
        
        @Override
        public void refund(double amount) {
            System.out.println("通过Stripe退款: " + amount);
        }
    }
    
    class PaymentAdapter implements PaymentSystem {
        private ThirdPartyPayment thirdPartyPayment;
        
        public PaymentAdapter(ThirdPartyPayment thirdPartyPayment) {
            this.thirdPartyPayment = thirdPartyPayment;
        }
        
        @Override
        public void pay(double amount) {
            thirdPartyPayment.processPayment(amount, "CNY");
        }
    }
    
    class PaymentProcessor {
        public void processPayment(PaymentSystem paymentSystem, double amount) {
            paymentSystem.pay(amount);
        }
    }
    */
}