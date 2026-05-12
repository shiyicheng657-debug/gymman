/*
Navicat MySQL Data Transfer

Source Server         : localhost_3306
Source Server Version : 50515
Source Host           : localhost:3306
Source Database       : gym_management

Target Server Type    : MYSQL
Target Server Version : 50515
File Encoding         : 65001

Date: 2026-05-08 21:08:51
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for `admin_account`
-- ----------------------------
DROP TABLE IF EXISTS `admin_account`;
CREATE TABLE `admin_account` (
  `admin_id` varchar(32) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `display_name` varchar(50) NOT NULL,
  `contact` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`admin_id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of admin_account
-- ----------------------------
INSERT INTO `admin_account` VALUES ('A001', 'admin', 'admin123', '系统管理员', '010-88886666');

-- ----------------------------
-- Table structure for `booking`
-- ----------------------------
DROP TABLE IF EXISTS `booking`;
CREATE TABLE `booking` (
  `booking_id` varchar(32) NOT NULL,
  `member_id` varchar(32) NOT NULL,
  `course_id` varchar(32) NOT NULL,
  `booking_date` datetime NOT NULL,
  `booking_status` varchar(20) NOT NULL,
  PRIMARY KEY (`booking_id`),
  KEY `fk_booking_member` (`member_id`),
  KEY `fk_booking_course` (`course_id`),
  CONSTRAINT `fk_booking_course` FOREIGN KEY (`course_id`) REFERENCES `fitness_course` (`course_id`),
  CONSTRAINT `fk_booking_member` FOREIGN KEY (`member_id`) REFERENCES `member` (`member_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of booking
-- ----------------------------
INSERT INTO `booking` VALUES ('1', 'M001', 'F001', '2026-05-08 15:19:28', '取消');
INSERT INTO `booking` VALUES ('B20260508210520662', 'M001', 'F002', '2026-05-08 21:05:20', '待确认');
INSERT INTO `booking` VALUES ('d88b22e732dc4782b41e0df3f24fe444', 'M001', 'F001', '2026-05-08 20:54:18', '待确认');

-- ----------------------------
-- Table structure for `coach`
-- ----------------------------
DROP TABLE IF EXISTS `coach`;
CREATE TABLE `coach` (
  `coach_id` varchar(32) NOT NULL,
  `name` varchar(50) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `contact` varchar(50) DEFAULT NULL,
  `qualification` varchar(100) DEFAULT NULL,
  `available_time` varchar(100) DEFAULT NULL,
  `other_info` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`coach_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of coach
-- ----------------------------
INSERT INTO `coach` VALUES ('C001', '王教练', '男', '13800000001', 'NSCA-CPT', '周一至周五 18:00-21:00', '擅长力量训练与增肌指导');
INSERT INTO `coach` VALUES ('C002', '李教练', '女', '13800000002', '高级瑜伽认证', '周二至周日 10:00-17:00', '擅长瑜伽、塑形与康复训练');

-- ----------------------------
-- Table structure for `fitness_course`
-- ----------------------------
DROP TABLE IF EXISTS `fitness_course`;
CREATE TABLE `fitness_course` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `course_id` varchar(32) NOT NULL,
  `course_name` varchar(100) NOT NULL,
  `course_desc` varchar(255) DEFAULT NULL,
  `course_time` datetime NOT NULL,
  `course_location` varchar(100) DEFAULT NULL,
  `coach_id` varchar(32) NOT NULL,
  `course_price` decimal(10,2) DEFAULT '0.00',
  `course_capacity` int(11) DEFAULT '20',
  PRIMARY KEY (`id`),
  UNIQUE KEY `course_id` (`course_id`),
  KEY `fk_course_coach` (`coach_id`),
  CONSTRAINT `fk_course_coach` FOREIGN KEY (`coach_id`) REFERENCES `coach` (`coach_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of fitness_course
-- ----------------------------
INSERT INTO `fitness_course` VALUES ('1', 'F001', '燃脂搏击', '中高强度有氧课程，适合减脂塑形会员', '2026-04-25 19:00:00', 'A馆 201', 'C001', '79.00', '30');
INSERT INTO `fitness_course` VALUES ('2', 'F002', '基础瑜伽', '舒缓拉伸与核心训练，适合初学者', '2026-04-26 10:00:00', 'B馆 305', 'C002', '59.00', '25');
INSERT INTO `fitness_course` VALUES ('3', 'F003', '力量循环训练', '结合器械与自重动作，提高基础力量', '2026-04-27 18:30:00', '综合训练区', 'C001', '89.00', '20');

-- ----------------------------
-- Table structure for `member`
-- ----------------------------
DROP TABLE IF EXISTS `member`;
CREATE TABLE `member` (
  `member_id` varchar(32) NOT NULL,
  `name` varchar(50) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `birth_date` date DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `register_date` date NOT NULL,
  `member_level` varchar(20) DEFAULT NULL,
  `member_status` varchar(20) NOT NULL,
  `emergency_contact` varchar(50) DEFAULT NULL,
  `other_info` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`member_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of member
-- ----------------------------
INSERT INTO `member` VALUES ('M001', '张三', '男', '1998-05-20', '13911111111', 'zhangsan@test.com', '2026-04-24', '金卡', '活跃', '张父 13911110000', '目标：增肌；身体状况：健康');
INSERT INTO `member` VALUES ('M002', '李四', '女', '1995-10-03', '13922222222', 'lisi@test.com', '2026-04-24', '银卡', '暂停', '李母 13922220000', '目标：减脂；身体状况：膝盖需避免高冲击训练');
INSERT INTO `member` VALUES ('M003', '小妹', '女', '2026-05-08', '12312312313', '12313123123', '2026-05-15', '普通', '过期', 'asdadsadad', 'asdadad');
