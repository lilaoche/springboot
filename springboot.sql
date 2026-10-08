/*
 Navicat Premium Dump SQL

 Source Server         : 本地测试环境
 Source Server Type    : MySQL
 Source Server Version : 80028 (8.0.28)
 Source Host           : localhost:3306
 Source Schema         : springboot

 Target Server Type    : MySQL
 Target Server Version : 80028 (8.0.28)
 File Encoding         : 65001

 Date: 14/11/2025 17:27:23
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `sex` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '性别',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `roleName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `role_id` int NULL DEFAULT NULL,
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '管理员头像地址',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `role_id`(`role_id` ASC) USING BTREE,
  CONSTRAINT `admin_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 53 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (3, 'admin', '123456', '男', 25, '18888222999', '超级管理员', 16, '1763107088914');
INSERT INTO `admin` VALUES (4, '张老师', '123456', '男', 25, '18844489999', '老师', 14, '1763112378490');
INSERT INTO `admin` VALUES (6, '赵老师', '123456', '女', 25, '18888889999', '老师', 14, '1763110413111');
INSERT INTO `admin` VALUES (7, '张三', '123456', '男', 25, '18888889999', '学生', 13, NULL);
INSERT INTO `admin` VALUES (52, '戴春丽', '671890', '男', 13, '13425671890', '学生', 13, '1763107160232');

-- ----------------------------
-- Table structure for approval_step
-- ----------------------------
DROP TABLE IF EXISTS `approval_step`;
CREATE TABLE `approval_step`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '审批步骤主键ID',
  `audit_id` int NULL DEFAULT NULL COMMENT '关联的请假id',
  `step_order` int NULL DEFAULT NULL COMMENT '步骤顺序号（从1开始）',
  `role` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '角色类型（提交人/审批人）',
  `user_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '相关人员姓名',
  `status` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '步骤状态（待处理/已通过/已拒绝）',
  `reason` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '提交原因',
  `comment` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '审批意见',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `approvetime` datetime NULL DEFAULT NULL COMMENT '审批日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 70 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '审批步骤表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of approval_step
-- ----------------------------
INSERT INTO `approval_step` VALUES (29, 18, 0, 'submitter', '张三', '待审核', '相亲', NULL, '2025-02-26 12:34:36', NULL, NULL);
INSERT INTO `approval_step` VALUES (30, 18, 1, 'approver', '一号审核员', '审核不通过', NULL, '不通过', NULL, NULL, '2025-02-26 12:35:13');
INSERT INTO `approval_step` VALUES (31, 18, 2, 'submitter', '张三', '待审核', '相亲', NULL, '2025-02-26 12:35:34', NULL, NULL);
INSERT INTO `approval_step` VALUES (32, 19, 0, 'submitter', '张老师', '待审核', '搬家', NULL, '2025-02-26 12:36:05', NULL, NULL);
INSERT INTO `approval_step` VALUES (33, 18, 3, 'approver', '一号审核员', '审核通过', NULL, '', NULL, NULL, '2025-02-26 21:13:13');
INSERT INTO `approval_step` VALUES (34, 20, 0, 'submitter', '赵六', '待审核', '赵六请假', NULL, '2025-02-26 21:16:53', NULL, NULL);
INSERT INTO `approval_step` VALUES (35, 20, 1, 'approver', '一号审核员', '审核不通过', NULL, '不通过', NULL, NULL, '2025-02-26 21:17:45');
INSERT INTO `approval_step` VALUES (36, 21, 0, 'submitter', '张三', '待审核', '测试', NULL, '2025-02-26 21:36:20', NULL, NULL);
INSERT INTO `approval_step` VALUES (37, 21, 1, 'approver', '一号审核员', '审核不通过', NULL, '驳回', NULL, '2025-02-26 22:55:38', '2025-02-26 21:39:54');
INSERT INTO `approval_step` VALUES (38, 19, 1, 'approver', '一号审核员', '审核不通过', NULL, '驳回', NULL, NULL, '2025-02-26 21:43:28');
INSERT INTO `approval_step` VALUES (39, 21, 2, 'submitter', '张三', '待审核', '测试', NULL, '2025-02-26 23:12:54', NULL, NULL);
INSERT INTO `approval_step` VALUES (40, 21, 3, 'approver', '一号审核员', '审核通过', NULL, '通过', NULL, NULL, '2025-02-26 23:13:25');
INSERT INTO `approval_step` VALUES (41, 21, 4, 'approver', '一号审核员', '审核通过', NULL, '通过', NULL, NULL, '2025-02-26 23:13:25');
INSERT INTO `approval_step` VALUES (42, 22, 0, 'submitter', '张三', '待审核', '1', NULL, '2025-02-26 23:18:54', NULL, NULL);
INSERT INTO `approval_step` VALUES (43, 23, 0, 'submitter', '张三', '待审核', '2', NULL, '2025-02-26 23:24:23', NULL, NULL);
INSERT INTO `approval_step` VALUES (44, 22, 1, 'approver', '张三', '审核通过', NULL, '2', NULL, NULL, '2025-02-26 23:24:48');
INSERT INTO `approval_step` VALUES (45, 24, 0, 'submitter', '张三', '待审核', '测试', NULL, '2025-02-27 10:46:39', NULL, NULL);
INSERT INTO `approval_step` VALUES (46, 24, 1, 'approver', '张三', '审核通过', NULL, '同意', NULL, NULL, '2025-02-27 10:47:42');
INSERT INTO `approval_step` VALUES (47, 25, 0, 'submitter', '张三', '待审核', '测试2', NULL, '2025-02-27 10:49:36', NULL, NULL);
INSERT INTO `approval_step` VALUES (48, 25, 1, 'approver', '张三', '审核不通过', NULL, '驳回', NULL, NULL, '2025-02-27 10:50:20');
INSERT INTO `approval_step` VALUES (49, 26, 0, 'submitter', '张三', '待审核', '测试3', NULL, '2025-02-27 10:56:28', NULL, NULL);
INSERT INTO `approval_step` VALUES (50, 26, 1, 'approver', '二号审核员', '审核通过', NULL, '1', NULL, NULL, '2025-02-27 10:56:45');
INSERT INTO `approval_step` VALUES (51, 27, 0, 'submitter', '张三', '待审核', '测试4', NULL, '2025-02-27 10:58:55', NULL, NULL);
INSERT INTO `approval_step` VALUES (52, 27, 1, 'approver', '二号审核员', '审核不通过', NULL, '驳回', NULL, NULL, '2025-02-27 11:00:17');
INSERT INTO `approval_step` VALUES (53, 27, 2, 'submitter', '张三', '待审核', '再次请假', NULL, '2025-02-27 12:05:16', NULL, NULL);
INSERT INTO `approval_step` VALUES (54, 27, 3, 'approver', '二号审核员', '审核不通过', NULL, '再次驳回', NULL, NULL, '2025-02-27 12:05:49');
INSERT INTO `approval_step` VALUES (55, 27, 4, 'submitter', '张三', '待审核', '第三次请假', NULL, '2025-02-27 12:06:46', NULL, NULL);
INSERT INTO `approval_step` VALUES (56, 27, 5, 'approver', '二号审核员', '审核不通过', NULL, '驳', NULL, NULL, '2025-02-27 12:07:17');
INSERT INTO `approval_step` VALUES (57, 27, 6, 'submitter', '张三', '待审核', '第4次请假', NULL, '2025-02-27 12:08:03', NULL, NULL);
INSERT INTO `approval_step` VALUES (58, 27, 7, 'approver', '二号审核员', '审核通过', NULL, '同意', NULL, NULL, '2025-02-27 12:08:34');
INSERT INTO `approval_step` VALUES (59, 25, 2, 'submitter', '张三', '待审核', '测试2', NULL, '2025-02-27 14:18:44', NULL, NULL);
INSERT INTO `approval_step` VALUES (60, 25, 3, 'approver', '二号审核员', '审核不通过', NULL, '驳回', NULL, NULL, '2025-02-27 14:19:13');
INSERT INTO `approval_step` VALUES (61, 25, 4, 'submitter', '张三', '待审核', '测试2', NULL, '2025-02-27 14:19:37', NULL, NULL);
INSERT INTO `approval_step` VALUES (62, 25, 5, 'approver', '二号审核员', '审核不通过', NULL, '驳回', NULL, NULL, '2025-02-27 14:19:58');
INSERT INTO `approval_step` VALUES (63, 25, 6, 'submitter', '张三', '待审核', '测试2', NULL, '2025-02-27 20:34:40', NULL, NULL);
INSERT INTO `approval_step` VALUES (64, 28, 0, 'submitter', '张三', '待审核', '生病', NULL, '2025-02-27 20:35:05', NULL, NULL);
INSERT INTO `approval_step` VALUES (65, 28, 1, 'approver', 'admin', '审核通过', NULL, '通过', NULL, NULL, '2025-02-27 20:36:03');
INSERT INTO `approval_step` VALUES (66, 29, 0, 'submitter', '张三', '待审核', '1', NULL, '2025-02-27 21:45:29', NULL, NULL);
INSERT INTO `approval_step` VALUES (67, 29, 1, 'approver', 'admin', '审核不通过', NULL, '1', NULL, NULL, '2025-02-27 21:45:55');
INSERT INTO `approval_step` VALUES (68, 29, 2, 'submitter', '张三', '待审核', '1', NULL, '2025-02-27 21:46:20', NULL, NULL);
INSERT INTO `approval_step` VALUES (69, 30, 0, 'submitter', '张三', '待审核', '相亲', NULL, '2025-02-27 21:49:57', NULL, NULL);

-- ----------------------------
-- Table structure for audit
-- ----------------------------
DROP TABLE IF EXISTS `audit`;
CREATE TABLE `audit`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请假原由',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请假日期',
  `day` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请假天数',
  `userId` int NULL DEFAULT NULL COMMENT '请假用户ID',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核状态',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核意见',
  `approver` int NULL DEFAULT NULL COMMENT '审批人',
  `approvetime` datetime NULL DEFAULT NULL COMMENT '审批日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '请假审核表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of audit
-- ----------------------------
INSERT INTO `audit` VALUES (18, '相亲', '2025-02-26', '1', 7, '审核通过', '', 34, '2025-02-26 21:13:13');
INSERT INTO `audit` VALUES (19, '搬家', '2025-02-27', '2', 4, '审核不通过', '驳回', 34, '2025-02-26 21:43:28');
INSERT INTO `audit` VALUES (20, '赵六请假', '2025-02-05', '2', 31, '审核不通过', '不通过', 34, '2025-02-26 21:17:45');
INSERT INTO `audit` VALUES (21, '测试', '2025-02-26', '2', 7, '审核通过', '通过', 34, '2025-02-26 23:13:25');
INSERT INTO `audit` VALUES (22, '1', '2025-02-26', '2', 7, '审核通过', '2', 34, '2025-02-26 23:24:48');
INSERT INTO `audit` VALUES (23, '2', '2025-02-25', '1', 7, '待审核', NULL, 34, NULL);
INSERT INTO `audit` VALUES (24, '测试', '2025-02-27', '2', 7, '审核通过', '同意', 35, '2025-02-27 10:47:42');
INSERT INTO `audit` VALUES (25, '测试2', '2025-02-26', '2', 7, '待审核', '驳回', 34, '2025-02-27 14:19:58');
INSERT INTO `audit` VALUES (26, '测试3', '2025-02-26', '2', 7, '审核通过', '1', 35, '2025-02-27 10:56:45');
INSERT INTO `audit` VALUES (27, '第4次请假', '2025-02-26', '2', 7, '审核通过', '同意', 35, '2025-02-27 12:08:34');
INSERT INTO `audit` VALUES (28, '生病', '2025-02-04', '1', 7, '审核通过', '通过', 3, '2025-02-27 20:36:03');
INSERT INTO `audit` VALUES (29, '1', '2025-02-11', '1', 7, '待审核', '1', 3, '2025-02-27 21:45:55');
INSERT INTO `audit` VALUES (30, '相亲', '2025-02-20', '2', 7, '待审核', NULL, 3, NULL);

-- ----------------------------
-- Table structure for book
-- ----------------------------
DROP TABLE IF EXISTS `book`;
CREATE TABLE `book`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图书名称',
  `price` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图书价格',
  `author` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图书作者',
  `press` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图书出版社',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图书封面',
  `typeId` int NULL DEFAULT NULL COMMENT '图书分类ID',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '图书介绍',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '图书信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of book
-- ----------------------------
INSERT INTO `book` VALUES (1, 'Java基础', '39', '张三', '清华大学出版社', '1763091185185', 3, '<h2><b id=\"07t3a\">欢迎来到武哥的B站</b>：<a target=\"_blank\" href=\"https://space.bilibili.com/432113931\">武哥聊编程</a></h2><p><b>Java是什么？</b></p><p>Java是一杯咖啡，一包抽纸，一个bug调一天……</p><pre><code class=\"Java\">@SpringBootApplication\n@MapperScan(\"com.example.dao\")\npublic class SpringbootApplication {\n\n    private static final Logger log = LoggerFactory.getLogger(SpringbootApplication.class);\n\n    public static void main(String[] args) {\n        SpringApplication.run(SpringbootApplication.class, args);\n\n        log.info(\"|******************************************|\");\n        log.info(\"|*         原创UP主 * 武哥聊编程             *|\");\n        log.info(\"|*         软件定制 * 原创手撸               *|\");\n        log.info(\"|*         质量保证 * 值得信赖               *|\");\n        log.info(\"|*         联系微信 * nsw694076359          *|\");\n        log.info(\"|******************************************|\");\n    }\n\n}</code></pre><p><img src=\"http://localhost:8080/api/files/1695306887263\" alt=\"武哥已经给你狗头警告了，还不快去三连走一波！！\" data-href=\"http%3A%2F%2Flocalhost%3A8080%2Fapi%2Ffiles%2F1695306887263\" style=\"max-width:100%;\" contenteditable=\"false\" width=\"100%\"/></p><p>下载地址：请点我☞<a target=\"_blank\" href=\"https://www.baidu.com\">https://www.baidu.com</a></p><p><br/></p><p><br/></p><p><br/></p>');
INSERT INTO `book` VALUES (3, 'Java进阶', '49', '李四', '清华大学出版社', '1692190409214', 41, '<p>滴滴滴</p>');
INSERT INTO `book` VALUES (4, 'python基础', '40', '张三', '人民邮电出版社', '1692190416820', 4, NULL);
INSERT INTO `book` VALUES (5, 'python进阶', '59', '李四', '人民邮电出版社', '1763091238734', 1, '');
INSERT INTO `book` VALUES (6, '计算机基础', '29', '王五', '电子工业出版社', '1692191048813', 3, '');
INSERT INTO `book` VALUES (9, 'python进阶2', '59', '李四', '人民邮电出版社', '1692190443726', 3, NULL);
INSERT INTO `book` VALUES (10, '漫画大王', '29', '王五', '电子工业出版社', '1692191048813', 42, NULL);
INSERT INTO `book` VALUES (11, 'python进阶3', '59', '李四', '人民邮电出版社', '1692190443726', 1, NULL);
INSERT INTO `book` VALUES (13, '武哥带小白做毕设', '9.9', '武哥', '清华大学出版社', '1695304219863', 3, '<p>666</p><p>哦就阿里金额发几万i了飞机啊</p><p>发来王金娥覅了解啊我i了激发我</p><p>会计法离我家额覅拉我解法</p>');
INSERT INTO `book` VALUES (14, '33', NULL, NULL, NULL, NULL, NULL, '');

-- ----------------------------
-- Table structure for hotel
-- ----------------------------
DROP TABLE IF EXISTS `hotel`;
CREATE TABLE `hotel`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '酒店名称',
  `price` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '入住价格',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '酒店图片',
  `num` int NULL DEFAULT NULL COMMENT '剩余间数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '酒店信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of hotel
-- ----------------------------
INSERT INTO `hotel` VALUES (1, '经典大床房', '159', '1692190357585', 8);
INSERT INTO `hotel` VALUES (3, '标准间', '99', '1692190409214', 15);
INSERT INTO `hotel` VALUES (4, '比翼双飞间', '299', '1692190416820', 0);
INSERT INTO `hotel` VALUES (5, '至尊豪华间', '499', '1692190443726', 5);
INSERT INTO `hotel` VALUES (8, '经济大床房', '199', '1693402429696', 10);

-- ----------------------------
-- Table structure for log
-- ----------------------------
DROP TABLE IF EXISTS `log`;
CREATE TABLE `log`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作时间',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `ip` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人IP',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 323 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '操作日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log
-- ----------------------------
INSERT INTO `log` VALUES (42, '删除图书信息', '2023-09-03 22:06:49', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (43, '修改图书信息', '2023-09-03 22:13:20', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (44, '修改图书信息', '2023-09-03 22:14:18', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (46, '登录该系统', '2023-09-03 22:24:11', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (47, '登录该系统', '2023-09-03 22:24:31', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (48, '用户登录', '2023-09-06 20:08:47', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (49, '登录该系统', '2023-09-06 22:00:20', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (50, '登录该系统', '2023-09-06 22:00:37', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (51, '更新日志操作', '2023-09-06 22:29:00', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (52, '更新日志操作', '2023-09-06 22:32:16', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (53, '登录该系统', '2023-09-07 23:35:58', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (54, '登录该系统', '2023-09-07 23:36:12', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (55, '登录该系统', '2023-09-07 23:37:17', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (56, '登录该系统', '2023-09-07 23:37:25', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (57, '登录该系统', '2023-09-07 23:37:39', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (58, '登录该系统', '2023-09-07 23:38:14', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (59, '登录该系统', '2023-09-07 23:39:23', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (60, '登录该系统', '2023-09-07 23:49:20', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (61, '登录该系统', '2023-09-07 23:49:24', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (62, '登录该系统', '2023-09-07 23:51:41', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (63, '登录该系统', '2023-09-08 00:17:15', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (64, '登录该系统', '2023-09-09 14:26:51', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (65, '登录该系统', '2023-09-09 20:34:23', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (66, '登录该系统', '2023-09-09 21:13:39', '赵六', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (67, '登录该系统', '2023-09-09 21:13:56', '赵六', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (68, '登录该系统', '2023-09-09 21:14:22', '赵六', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (69, '登录该系统', '2023-09-09 21:20:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (70, '登录该系统', '2023-09-09 21:21:22', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (71, '登录该系统', '2023-09-09 21:22:40', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (72, '登录该系统', '2023-09-09 21:23:40', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (73, '登录该系统', '2023-09-09 21:23:50', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (74, '登录该系统', '2023-09-09 21:24:11', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (75, '登录该系统', '2023-09-09 21:24:15', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (76, '登录该系统', '2023-09-09 21:24:18', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (77, '登录该系统', '2023-09-09 21:24:25', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (78, '登录该系统', '2023-09-09 21:24:33', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (79, '登录该系统', '2023-09-09 21:26:02', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (80, '登录该系统', '2023-09-09 21:28:45', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (81, '登录该系统', '2023-09-09 21:28:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (82, '登录该系统', '2023-09-09 21:55:59', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (83, '登录该系统', '2023-09-11 00:52:22', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (84, '更新日志操作', '2023-09-11 02:26:05', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (85, '更新日志操作', '2023-09-11 02:27:33', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (86, '更新日志操作', '2023-09-11 02:29:45', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (87, '更新日志操作', '2023-09-11 02:30:11', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (88, '更新日志操作', '2023-09-11 02:30:15', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (89, '更新日志操作', '2023-09-11 02:30:17', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (90, '修改图书信息', '2023-09-11 02:31:22', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (91, '登录该系统', '2023-09-11 20:39:54', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (92, '登录该系统', '2023-09-12 20:27:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (93, '修改图书信息', '2023-09-12 21:13:52', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (94, '登录该系统', '2023-09-15 20:46:42', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (95, '修改图书信息', '2023-09-15 20:57:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (96, '修改图书信息', '2023-09-15 21:09:20', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (97, '修改图书信息', '2023-09-15 21:10:08', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (98, '修改图书信息', '2023-09-15 21:10:43', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (99, '修改图书信息', '2023-09-15 21:11:37', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (100, '修改图书信息', '2023-09-15 21:17:00', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (101, '修改图书信息', '2023-09-15 21:17:09', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (102, '修改图书信息', '2023-09-15 21:17:21', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (103, '修改图书信息', '2023-09-15 21:19:15', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (104, '修改图书信息', '2023-09-15 21:22:02', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (105, '修改图书信息', '2023-09-15 21:22:11', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (106, '登录该系统', '2023-09-20 13:01:34', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (107, '登录该系统', '2023-09-21 14:01:23', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (108, '修改图书信息', '2023-09-21 14:11:43', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (109, '修改图书信息', '2023-09-21 14:14:01', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (110, '修改图书信息', '2023-09-21 14:19:09', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (111, '修改图书信息', '2023-09-21 14:20:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (112, '修改图书信息', '2023-09-21 14:21:05', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (113, '登录该系统', '2023-09-21 21:26:39', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (114, '修改图书信息', '2023-09-21 21:50:42', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (115, '修改图书信息', '2023-09-21 22:00:15', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (116, '修改图书信息', '2023-09-21 22:00:21', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (117, '修改图书信息', '2023-09-21 22:12:29', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (118, '修改图书信息', '2023-09-21 22:12:33', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (119, '修改图书信息', '2023-09-21 22:12:56', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (120, '修改图书信息', '2023-09-21 22:15:45', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (121, '修改图书信息', '2023-09-21 22:15:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (122, '修改图书信息', '2023-09-21 22:16:00', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (123, '修改图书信息', '2023-09-21 22:16:09', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (124, '修改图书信息', '2023-09-21 22:16:20', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (125, '修改图书信息', '2023-09-21 22:31:48', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (126, '修改图书信息', '2023-09-21 22:34:49', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (127, '修改图书信息', '2023-09-21 22:35:40', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (128, '修改图书信息', '2023-09-21 22:36:16', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (129, '登录该系统', '2023-09-21 22:46:43', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (130, '登录该系统', '2023-09-21 22:47:08', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (131, '登录该系统', '2025-02-24 10:02:24', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (132, '登录该系统', '2025-02-24 10:02:32', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (133, '登录该系统', '2025-02-24 10:04:29', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (134, '登录该系统', '2025-02-24 10:05:09', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (135, '登录该系统', '2025-02-24 10:06:24', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (136, '登录该系统', '2025-02-24 11:13:01', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (137, '登录该系统', '2025-02-24 11:13:48', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (138, '登录该系统', '2025-02-24 11:20:11', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (139, '登录该系统', '2025-02-24 11:20:19', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (140, '登录该系统', '2025-02-24 12:32:37', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (141, '登录该系统', '2025-02-24 12:45:45', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (142, '登录该系统', '2025-02-24 12:45:54', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (143, '登录该系统', '2025-02-24 12:54:36', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (144, '登录该系统', '2025-02-24 12:54:42', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (145, '登录该系统', '2025-02-24 20:34:54', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (146, '登录该系统', '2025-02-24 20:36:48', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (147, '登录该系统', '2025-02-24 21:51:48', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (148, '登录该系统', '2025-02-24 21:52:25', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (149, '登录该系统', '2025-02-24 22:26:34', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (150, '登录该系统', '2025-02-24 22:27:03', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (151, '登录该系统', '2025-02-24 22:27:31', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (152, '登录该系统', '2025-02-24 22:28:00', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (153, '登录该系统', '2025-02-24 23:00:46', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (154, '登录该系统', '2025-02-24 23:00:57', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (155, '登录该系统', '2025-02-24 23:09:42', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (156, '登录该系统', '2025-02-24 23:28:29', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (157, '登录该系统', '2025-02-24 23:31:27', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (158, '登录该系统', '2025-02-24 23:33:27', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (159, '登录该系统', '2025-02-24 23:34:03', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (160, '登录该系统', '2025-02-24 23:37:57', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (161, '登录该系统', '2025-02-24 23:38:39', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (162, '登录该系统', '2025-02-24 23:43:22', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (163, '登录该系统', '2025-02-24 23:43:49', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (164, '登录该系统', '2025-02-24 23:46:51', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (165, '登录该系统', '2025-02-24 23:47:13', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (166, '登录该系统', '2025-02-25 00:34:26', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (167, '登录该系统', '2025-02-25 00:42:02', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (168, '登录该系统', '2025-02-25 00:43:06', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (169, '登录该系统', '2025-02-25 00:43:31', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (170, '登录该系统', '2025-02-25 00:43:46', '赵老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (171, '登录该系统', '2025-02-25 00:44:24', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (172, '登录该系统', '2025-02-25 00:44:31', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (173, '登录该系统', '2025-02-25 00:45:14', '赵老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (174, '登录该系统', '2025-02-25 00:45:28', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (175, '登录该系统', '2025-02-25 00:46:52', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (176, '登录该系统', '2025-02-25 00:47:29', '赵老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (177, '登录该系统', '2025-02-25 00:56:02', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (178, '登录该系统', '2025-02-25 00:56:32', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (179, '登录该系统', '2025-02-25 22:37:41', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (180, '登录该系统', '2025-02-25 22:37:52', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (181, '登录该系统', '2025-02-25 22:38:25', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (182, '登录该系统', '2025-02-25 22:40:32', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (183, '登录该系统', '2025-02-25 22:40:53', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (184, '登录该系统', '2025-02-25 22:51:52', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (185, '登录该系统', '2025-02-25 23:24:35', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (186, '登录该系统', '2025-02-25 23:25:01', '钱老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (187, '登录该系统', '2025-02-25 23:29:59', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (188, '登录该系统', '2025-02-25 23:32:13', '钱老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (189, '登录该系统', '2025-02-26 01:57:44', '钱老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (190, '登录该系统', '2025-02-26 12:13:07', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (191, '登录该系统', '2025-02-26 12:17:53', '审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (192, '登录该系统', '2025-02-26 12:25:14', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (193, '登录该系统', '2025-02-26 12:25:55', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (194, '登录该系统', '2025-02-26 12:27:40', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (195, '登录该系统', '2025-02-26 12:34:59', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (196, '登录该系统', '2025-02-26 12:35:24', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (197, '登录该系统', '2025-02-26 12:35:49', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (198, '登录该系统', '2025-02-26 12:38:05', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (199, '登录该系统', '2025-02-26 12:39:07', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (200, '登录该系统', '2025-02-26 16:53:38', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (201, '登录该系统', '2025-02-26 21:10:38', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (202, '登录该系统', '2025-02-26 21:12:53', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (203, '登录该系统', '2025-02-26 21:15:59', '赵六', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (204, '登录该系统', '2025-02-26 21:17:14', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (205, '登录该系统', '2025-02-26 21:18:03', '赵六', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (206, '登录该系统', '2025-02-26 21:18:03', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (207, '登录该系统', '2025-02-26 21:22:01', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (208, '登录该系统', '2025-02-26 21:24:20', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (209, '登录该系统', '2025-02-26 21:24:44', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (210, '登录该系统', '2025-02-26 21:36:29', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (211, '登录该系统', '2025-02-26 21:43:41', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (212, '登录该系统', '2025-02-26 22:56:05', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (213, '登录该系统', '2025-02-26 23:08:15', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (214, '登录该系统', '2025-02-26 23:13:14', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (215, '登录该系统', '2025-02-26 23:18:42', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (216, '登录该系统', '2025-02-26 23:24:36', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (217, '登录该系统', '2025-02-27 10:46:25', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (218, '登录该系统', '2025-02-27 10:47:04', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (219, '登录该系统', '2025-02-27 10:49:21', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (220, '登录该系统', '2025-02-27 10:49:59', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (221, '登录该系统', '2025-02-27 10:50:05', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (222, '登录该系统', '2025-02-27 10:56:09', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (223, '登录该系统', '2025-02-27 10:56:16', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (224, '登录该系统', '2025-02-27 10:56:38', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (225, '登录该系统', '2025-02-27 10:58:39', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (226, '登录该系统', '2025-02-27 10:59:10', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (227, '登录该系统', '2025-02-27 10:59:18', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (228, '登录该系统', '2025-02-27 10:59:30', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (229, '登录该系统', '2025-02-27 11:00:31', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (230, '登录该系统', '2025-02-27 12:05:29', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (231, '登录该系统', '2025-02-27 12:05:37', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (232, '登录该系统', '2025-02-27 12:06:03', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (233, '登录该系统', '2025-02-27 12:06:14', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (234, '登录该系统', '2025-02-27 12:06:22', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (235, '登录该系统', '2025-02-27 12:07:00', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (236, '登录该系统', '2025-02-27 12:07:30', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (237, '登录该系统', '2025-02-27 12:08:12', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (238, '登录该系统', '2025-02-27 14:17:13', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (239, '登录该系统', '2025-02-27 14:17:20', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (240, '登录该系统', '2025-02-27 14:17:36', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (241, '登录该系统', '2025-02-27 14:18:27', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (242, '登录该系统', '2025-02-27 14:18:58', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (243, '登录该系统', '2025-02-27 14:19:05', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (244, '登录该系统', '2025-02-27 14:19:25', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (245, '登录该系统', '2025-02-27 14:19:48', '二号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (246, '登录该系统', '2025-02-27 14:20:09', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (247, '登录该系统', '2025-02-27 20:35:18', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (248, '登录该系统', '2025-02-27 21:21:23', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (249, '登录该系统', '2025-02-27 21:44:35', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (250, '登录该系统', '2025-02-27 21:45:12', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (251, '登录该系统', '2025-02-27 21:45:46', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (252, '登录该系统', '2025-02-27 21:46:11', '张三', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (253, '登录该系统', '2025-02-27 21:49:08', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (254, '登录该系统', '2025-03-03 20:47:48', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (255, '登录该系统', '2025-03-03 20:47:58', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (256, '登录该系统', '2025-03-03 20:57:29', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (257, '登录该系统', '2025-03-03 20:58:25', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (258, '登录该系统', '2025-03-03 21:01:12', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (259, '登录该系统', '2025-03-03 21:16:38', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (260, '登录该系统', '2025-06-03 19:39:46', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (261, '登录该系统', '2025-06-03 19:49:15', 'test', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (262, '登录该系统', '2025-06-03 19:50:47', 'teacher', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (263, '登录该系统', '2025-06-04 20:57:04', 'teacher', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (264, '登录该系统', '2025-06-04 20:57:33', 'fa', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (265, '登录该系统', '2025-06-05 06:48:36', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (266, '登录该系统', '2025-06-22 22:18:54', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (267, '登录该系统', '2025-07-02 21:59:22', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (268, '登录该系统', '2025-07-06 18:43:33', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (269, '登录该系统', '2025-07-07 20:51:29', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (270, '登录该系统', '2025-07-08 21:23:27', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (271, '修改图书信息', '2025-07-09 06:41:14', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (272, '登录该系统', '2025-07-09 21:31:34', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (273, '登录该系统', '2025-07-12 11:16:48', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (274, '登录该系统', '2025-07-13 19:28:05', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (275, '登录该系统', '2025-07-13 19:28:12', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (276, '登录该系统', '2025-07-14 20:05:51', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (277, '登录该系统', '2025-07-14 20:15:28', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (278, '登录该系统', '2025-07-14 20:15:37', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (279, '登录该系统', '2025-07-14 20:15:54', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (280, '登录该系统', '2025-07-14 20:16:47', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (281, '登录该系统', '2025-07-14 20:16:56', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (282, '登录该系统', '2025-07-14 20:17:04', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (283, '登录该系统', '2025-07-14 20:17:14', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (284, '登录该系统', '2025-07-14 20:18:27', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (285, '登录该系统', '2025-07-14 20:19:02', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (286, '登录该系统', '2025-07-14 20:22:17', '一号审核员', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (287, '登录该系统', '2025-07-14 21:07:57', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (288, '登录该系统', '2025-07-14 21:20:08', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (289, '登录该系统', '2025-07-14 21:20:16', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (290, '登录该系统', '2025-07-14 21:20:30', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (291, '登录该系统', '2025-07-14 21:22:39', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (292, '登录该系统', '2025-07-14 21:40:11', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (293, '登录该系统', '2025-07-15 20:38:11', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (294, '登录该系统', '2025-07-15 20:38:54', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (295, '登录该系统', '2025-07-15 20:39:28', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (296, '登录该系统', '2025-07-16 20:40:36', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (297, '登录该系统', '2025-07-17 22:05:42', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (298, '登录该系统', '2025-07-17 22:06:12', '', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (299, '登录该系统', '2025-07-17 22:06:20', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (300, '登录该系统', '2025-07-17 22:12:53', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (301, '登录该系统', '2025-07-18 20:11:10', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (302, '登录该系统', '2025-07-18 20:22:26', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (303, '登录该系统', '2025-07-18 20:22:32', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (304, '修改图书信息', '2025-07-18 21:58:03', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (305, '登录该系统', '2025-08-19 16:58:27', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (306, '登录该系统', '2025-08-19 19:00:04', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (307, '登录该系统', '2025-08-19 19:00:59', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (308, '登录该系统', '2025-11-13 17:03:26', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (309, '修改图书信息', '2025-11-14 09:24:48', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (310, '修改图书信息', '2025-11-14 11:33:07', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (311, '修改图书信息', '2025-11-14 11:33:16', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (312, '修改图书信息', '2025-11-14 11:33:26', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (313, '修改图书信息', '2025-11-14 11:34:04', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (314, '登录该系统', '2025-11-14 16:35:05', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (315, '登录该系统', '2025-11-14 16:51:21', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (316, '登录该系统', '2025-11-14 16:51:29', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (317, '登录该系统', '2025-11-14 16:54:03', '赵老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (318, '登录该系统', '2025-11-14 17:08:43', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (319, '登录该系统', '2025-11-14 17:25:13', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (320, '登录该系统', '2025-11-14 17:25:23', 'admin', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (321, '登录该系统', '2025-11-14 17:25:42', '张老师', '0:0:0:0:0:0:0:1');
INSERT INTO `log` VALUES (322, '登录该系统', '2025-11-14 17:26:05', 'admin', '0:0:0:0:0:0:0:1');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公告标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '公告内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公告时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (42, '百日依山尽', '黄河入海流', '2023-09-11 02:30:15');
INSERT INTO `notice` VALUES (43, '欲穷千里目', '更上一层楼', '2023-09-06 21:54:18');
INSERT INTO `notice` VALUES (45, '丞相祠堂何处寻', '锦官城外白森森', '2023-09-11 02:30:17');
INSERT INTO `notice` VALUES (46, '出师未捷身先死', '常使英雄泪满经', '2023-09-11 02:30:11');

-- ----------------------------
-- Table structure for reserve
-- ----------------------------
DROP TABLE IF EXISTS `reserve`;
CREATE TABLE `reserve`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `hotelId` int NULL DEFAULT NULL COMMENT '酒店ID',
  `userId` int NULL DEFAULT NULL COMMENT '用户ID',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '预订时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '预订信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of reserve
-- ----------------------------
INSERT INTO `reserve` VALUES (10, 1, 7, '2023-08-30 22:12:01');
INSERT INTO `reserve` VALUES (11, 4, 7, '2023-08-30 22:12:46');
INSERT INTO `reserve` VALUES (12, 4, 8, '2023-08-30 22:13:15');
INSERT INTO `reserve` VALUES (13, 1, 8, '2023-08-30 22:14:23');

-- ----------------------------
-- Table structure for role
-- ----------------------------
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of role
-- ----------------------------
INSERT INTO `role` VALUES (13, '学生', NULL);
INSERT INTO `role` VALUES (14, '老师', NULL);
INSERT INTO `role` VALUES (15, '普通用户', NULL);
INSERT INTO `role` VALUES (16, '超级管理员', NULL);
INSERT INTO `role` VALUES (20, '安全管理员', NULL);
INSERT INTO `role` VALUES (23, 'sss', NULL);
INSERT INTO `role` VALUES (24, '测试角色', '这是一个用于单元测试的角色');
INSERT INTO `role` VALUES (25, '测试角色', '这是一个用于单元测试的角色');

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '分类名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '分类介绍',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 49 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '图书分类表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of type
-- ----------------------------
INSERT INTO `type` VALUES (1, '情感类图书', '看的你哭的哇啦哇啦的，嘿嘿嘿1');
INSERT INTO `type` VALUES (3, '技术类图书', '赶紧学技术吧~~~');
INSERT INTO `type` VALUES (4, '生活类图书', '生活还是要过得精致一点');
INSERT INTO `type` VALUES (41, '悬疑类图书', '吓不死你！！！！');
INSERT INTO `type` VALUES (42, '漫画类图书', '这是漫画类图书');
INSERT INTO `type` VALUES (43, '222', '222');
INSERT INTO `type` VALUES (48, '旅游类图书', '书中介绍了很多景点');

SET FOREIGN_KEY_CHECKS = 1;
