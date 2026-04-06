-- 创建user表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(50) NOT NULL,
  `age` INT(11) NOT NULL,
  `email` VARCHAR(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入测试数据
INSERT INTO `user` (`name`, `age`, `email`) VALUES
('张三', 20, 'zhangsan@example.com'),
('李四', 25, 'lisi@example.com'),
('王五', 30, 'wangwu@example.com');