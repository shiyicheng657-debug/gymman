CREATE DATABASE IF NOT EXISTS gym_management
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE gym_management;

DROP TABLE IF EXISTS booking;
DROP TABLE IF EXISTS fitness_course;
DROP TABLE IF EXISTS coach;
DROP TABLE IF EXISTS admin_account;
DROP TABLE IF EXISTS member;

CREATE TABLE member (
  member_id         VARCHAR(32) PRIMARY KEY,
  name              VARCHAR(50) NOT NULL,
  gender            VARCHAR(10),
  birth_date        DATE,
  phone             VARCHAR(20),
  email             VARCHAR(100),
  register_date     DATE NOT NULL,
  member_level      VARCHAR(20),
  member_status     VARCHAR(20) NOT NULL,
  emergency_contact VARCHAR(50),
  other_info        VARCHAR(255)
);

CREATE TABLE coach (
  coach_id        VARCHAR(32) PRIMARY KEY,
  name            VARCHAR(50) NOT NULL,
  gender          VARCHAR(10),
  contact         VARCHAR(50),
  qualification   VARCHAR(100),
  available_time  VARCHAR(100),
  other_info      VARCHAR(255)
);

CREATE TABLE admin_account (
  admin_id        VARCHAR(32) PRIMARY KEY,
  username        VARCHAR(50) NOT NULL UNIQUE,
  password        VARCHAR(50) NOT NULL,
  display_name    VARCHAR(50) NOT NULL,
  contact         VARCHAR(50)
);

CREATE TABLE fitness_course (
  id               BIGINT PRIMARY KEY AUTO_INCREMENT,
  course_id        VARCHAR(32) NOT NULL UNIQUE,
  course_name      VARCHAR(100) NOT NULL,
  course_desc      VARCHAR(255),
  course_time      DATETIME NOT NULL,
  course_location  VARCHAR(100),
  coach_id         VARCHAR(32) NOT NULL,
  course_price     DECIMAL(10, 2) DEFAULT 0.00,
  course_capacity  INT DEFAULT 20,
  CONSTRAINT fk_course_coach FOREIGN KEY (coach_id) REFERENCES coach (coach_id)
);

CREATE TABLE booking (
  booking_id      VARCHAR(32) PRIMARY KEY,
  member_id       VARCHAR(32) NOT NULL,
  course_id       VARCHAR(32) NOT NULL,
  booking_date    DATETIME NOT NULL,
  booking_status  VARCHAR(20) NOT NULL,
  CONSTRAINT fk_booking_member FOREIGN KEY (member_id) REFERENCES member (member_id),
  CONSTRAINT fk_booking_course FOREIGN KEY (course_id) REFERENCES fitness_course (course_id)
);

INSERT INTO coach (coach_id, name, gender, contact, qualification, available_time, other_info) VALUES
('C001', '王教练', '男', '13800000001', 'NSCA-CPT', '周一至周五 18:00-21:00', '擅长力量训练与增肌指导'),
('C002', '李教练', '女', '13800000002', '高级瑜伽认证', '周二至周日 10:00-17:00', '擅长瑜伽、塑形与康复训练');

INSERT INTO admin_account (admin_id, username, password, display_name, contact) VALUES
('A001', 'admin', 'admin123', '系统管理员', '010-88886666');

INSERT INTO member (member_id, name, gender, birth_date, phone, email, register_date, member_level, member_status, emergency_contact, other_info) VALUES
('M001', '张三', '男', '1998-05-20', '13911111111', 'zhangsan@test.com', CURDATE(), '金卡', '活跃', '张父 13911110000', '目标：增肌；身体状况：健康'),
('M002', '李四', '女', '1995-10-03', '13922222222', 'lisi@test.com', CURDATE(), '银卡', '暂停', '李母 13922220000', '目标：减脂；身体状况：膝盖需避免高冲击训练'),
('M003', '王五', '男', '1992-08-12', '13933333333', 'wangwu@test.com', CURDATE(), '普通', '过期', '王姐 13933330000', '目标：改善心肺功能');

INSERT INTO fitness_course (course_id, course_name, course_desc, course_time, course_location, coach_id, course_price, course_capacity) VALUES
('F001', '燃脂搏击', '中高强度有氧课程，适合减脂塑形会员', '2026-04-25 19:00:00', 'A馆 201', 'C001', 79.00, 30),
('F002', '基础瑜伽', '舒缓拉伸与核心训练，适合初学者', '2026-04-26 10:00:00', 'B馆 305', 'C002', 59.00, 25),
('F003', '力量循环训练', '结合器械与自重动作，提高基础力量', '2026-04-27 18:30:00', '综合训练区', 'C001', 89.00, 20);

INSERT INTO booking (booking_id, member_id, course_id, booking_date, booking_status) VALUES
('B001', 'M001', 'F001', NOW(), '已确认'),
('B002', 'M002', 'F002', NOW(), '待确认');
