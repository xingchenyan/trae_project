package com.learn.ml.algorithm.string;

/**
 * 回文串判断
 * 时间复杂度：O(n)，其中n是字符串长度
 * 空间复杂度：O(1)
 */
public class Palindrome {
    
    /**
     * 判断字符串是否是回文串
     * @param s 输入字符串
     * @return 如果是回文串返回true，否则返回false
     */
    public static boolean isPalindrome(String s) {
        if (s == null || s.isEmpty()) {
            return true;
        }
        
        // 预处理：转换为小写并过滤非字母数字字符
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        
        String filtered = sb.toString();
        int left = 0;
        int right = filtered.length() - 1;
        
        // 双指针判断
        while (left < right) {
            if (filtered.charAt(left) != filtered.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    /**
     * 测试回文串判断
     */
    public static void main(String[] args) {
        String s1 = "A man, a plan, a canal: Panama";
        String s2 = "race a car";
        String s3 = "level";
        
        System.out.println("\"" + s1 + "\" 是回文串：" + isPalindrome(s1)); // true
        System.out.println("\"" + s2 + "\" 是回文串：" + isPalindrome(s2)); // false
        System.out.println("\"" + s3 + "\" 是回文串：" + isPalindrome(s3)); // true
    }
}