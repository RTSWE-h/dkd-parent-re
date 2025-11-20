/*
 Navicat Premium Data Transfer

 Source Server         : first
 Source Server Type    : MySQL
 Source Server Version : 80020
 Source Host           : localhost:3306
 Source Schema         : dkd

 Target Server Type    : MySQL
 Target Server Version : 80020
 File Encoding         : 65001

 Date: 15/10/2025 10:31:11
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for tb_partner
-- ----------------------------
DROP TABLE IF EXISTS `tb_partner`;
CREATE TABLE `tb_partner`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '合作商ID',
  `partner_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作商名称',
  `contact_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `profit_share` int(0) NULL DEFAULT NULL COMMENT '分成比例(%)',
  `account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作商表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_partner
-- ----------------------------
INSERT INTO `tb_partner` VALUES (1, '北京盛世商企管理有限公司', '张三', '13800138001', 30, 'bjsysq', 'e10adc3949ba59abbe56e057f20f883e', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '主要负责商业区点位');
INSERT INTO `tb_partner` VALUES (2, '北京宏图伟业有限公司', '李四', '13900139001', 25, 'bjhtwy', 'e10adc3949ba59abbe56e057f20f883e', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '覆盖多个区域的合作商');
INSERT INTO `tb_partner` VALUES (3, '北京恒通商贸有限公司', '王五', '13700137001', 20, 'bjhtsm', 'e10adc3949ba59abbe56e057f20f883e', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '专注社区点位');
INSERT INTO `tb_partner` VALUES (4, '北京华宇文旅发展有限公司', '赵六', '13600136001', 35, 'bjhywl', 'e10adc3949ba59abbe56e057f20f883e', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '景区和文旅点位为主');
INSERT INTO `tb_partner` VALUES (5, '北京科创园区管理有限公司', '钱七', '13500135001', 28, 'bjkcgy', 'e10adc3949ba59abbe56e057f20f883e', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '科技园区点位');

SET FOREIGN_KEY_CHECKS = 1;
