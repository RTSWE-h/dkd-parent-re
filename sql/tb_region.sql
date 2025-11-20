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

 Date: 15/10/2025 10:31:41
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for tb_region
-- ----------------------------
DROP TABLE IF EXISTS `tb_region`;
CREATE TABLE `tb_region`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '区域ID',
  `region_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '区域名称',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '区域表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_region
-- ----------------------------
INSERT INTO `tb_region` VALUES (1, '东城区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '北京市中心城区之一');
INSERT INTO `tb_region` VALUES (2, '西城区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '北京市中心城区之一');
INSERT INTO `tb_region` VALUES (3, '朝阳区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '北京市重要商业区');
INSERT INTO `tb_region` VALUES (4, '海淀区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '高校和科技企业集中地');
INSERT INTO `tb_region` VALUES (5, '丰台区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '城南主要区域');
INSERT INTO `tb_region` VALUES (6, '石景山区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '有多个文化景区');
INSERT INTO `tb_region` VALUES (7, '通州区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '北京城市副中心');
INSERT INTO `tb_region` VALUES (8, '顺义区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '有空港经济区');
INSERT INTO `tb_region` VALUES (9, '大兴区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '有北京大兴国际机场');
INSERT INTO `tb_region` VALUES (10, '房山区', '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '有多个历史文化景点');

SET FOREIGN_KEY_CHECKS = 1;
