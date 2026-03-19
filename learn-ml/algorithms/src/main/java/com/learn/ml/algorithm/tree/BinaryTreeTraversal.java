package com.learn.ml.algorithm.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * 二叉树遍历
 * 时间复杂度：O(n)，其中n是二叉树节点数
 * 空间复杂度：O(h)，其中h是二叉树高度
 */
public class BinaryTreeTraversal {
    
    /**
     * 前序遍历：根 -> 左 -> 右
     * @param root 二叉树根节点
     * @return 遍历结果列表
     */
    public static List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorderHelper(root, result);
        return result;
    }
    
    /**
     * 前序遍历辅助方法
     * @param root 当前节点
     * @param result 结果列表
     */
    private static void preorderHelper(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        // 访问根节点
        result.add(root.val);
        // 递归遍历左子树
        preorderHelper(root.left, result);
        // 递归遍历右子树
        preorderHelper(root.right, result);
    }
    
    /**
     * 中序遍历：左 -> 根 -> 右
     * @param root 二叉树根节点
     * @return 遍历结果列表
     */
    public static List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }
    
    /**
     * 中序遍历辅助方法
     * @param root 当前节点
     * @param result 结果列表
     */
    private static void inorderHelper(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        // 递归遍历左子树
        inorderHelper(root.left, result);
        // 访问根节点
        result.add(root.val);
        // 递归遍历右子树
        inorderHelper(root.right, result);
    }
    
    /**
     * 后序遍历：左 -> 右 -> 根
     * @param root 二叉树根节点
     * @return 遍历结果列表
     */
    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorderHelper(root, result);
        return result;
    }
    
    /**
     * 后序遍历辅助方法
     * @param root 当前节点
     * @param result 结果列表
     */
    private static void postorderHelper(TreeNode root, List<Integer> result) {
        if (root == null) {
            return;
        }
        // 递归遍历左子树
        postorderHelper(root.left, result);
        // 递归遍历右子树
        postorderHelper(root.right, result);
        // 访问根节点
        result.add(root.val);
    }
    
    /**
     * 测试二叉树遍历
     */
    public static void main(String[] args) {
        // 创建二叉树：
        //       1
        //      / \
        //     2   3
        //    / \
        //   4   5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        System.out.println("前序遍历：" + preorderTraversal(root)); // 1, 2, 4, 5, 3
        System.out.println("中序遍历：" + inorderTraversal(root));  // 4, 2, 5, 1, 3
        System.out.println("后序遍历：" + postorderTraversal(root)); // 4, 5, 2, 3, 1
    }
}