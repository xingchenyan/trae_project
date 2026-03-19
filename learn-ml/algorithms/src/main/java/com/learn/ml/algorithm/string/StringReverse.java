package com.learn.ml.algorithm.string;

/**
 * 字符串反转
 * 时间复杂度：O(n)，其中n是字符串长度
 * 空间复杂度：O(n)
 */
public class StringReverse {
    
    /**
     * 反转字符串
     * @param s 输入字符串
     * @return 反转后的字符串
     */
    public static String reverse(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        
        // 双指针交换字符
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        
        return new String(chars);
    }
    
    /**
     * 递归实现字符串反转
     * @param s 输入字符串
     * @return 反转后的字符串
     */
    public static String reverseRecursive(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        // 递归反转剩余部分
        return reverseRecursive(s.substring(1)) + s.charAt(0);
    }
    
    /**
     * 测试字符串反转
     */
    public static void main(String[] args) {
        String s = "Hello, World!";
        System.out.println("原始字符串：" + s);
        System.out.println("反转后（双指针）：" + reverse(s));
        System.out.println("反转后（递归）：" + reverseRecursive(s));
    }
}