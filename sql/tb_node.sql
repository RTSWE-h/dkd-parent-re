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

 Date: 15/10/2025 10:31:36
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for tb_node
-- ----------------------------
DROP TABLE IF EXISTS `tb_node`;
CREATE TABLE `tb_node`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '点位ID',
  `node_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '点位名称',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '详细地址',
  `business_type` int(0) NULL DEFAULT NULL COMMENT '商圈类型(1:商业区,2:住宅区,3:工业区,4:景区,5:交通枢纽)',
  `region_id` int(0) NOT NULL COMMENT '所属区域ID',
  `partner_id` int(0) NOT NULL COMMENT '所属合作商ID',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `region_id`(`region_id`) USING BTREE,
  INDEX `partner_id`(`partner_id`) USING BTREE,
  CONSTRAINT `tb_node_ibfk_1` FOREIGN KEY (`region_id`) REFERENCES `tb_region` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `tb_node_ibfk_2` FOREIGN KEY (`partner_id`) REFERENCES `tb_partner` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '点位表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_node
-- ----------------------------
INSERT INTO `tb_node` VALUES (1, '王府井步行街店', '北京市东城区王府井大街88号', 1, 1, 1, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '繁华商业区');
INSERT INTO `tb_node` VALUES (2, '天安门广场东侧店', '北京市东城区东长安街1号', 1, 1, 2, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '旅游热点区域');
INSERT INTO `tb_node` VALUES (3, '西单购物中心店', '北京市西城区西单北大街131号', 1, 2, 1, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '大型购物中心内');
INSERT INTO `tb_node` VALUES (4, '金融街中心店', '北京市西城区金融大街15号', 1, 2, 2, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '金融商务区');
INSERT INTO `tb_node` VALUES (5, '三里屯太古里店', '北京市朝阳区三里屯路19号', 1, 3, 1, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '时尚潮流商圈');
INSERT INTO `tb_node` VALUES (6, '国贸商城店', '北京市朝阳区建国门外大街1号', 1, 3, 2, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '高端商业综合体');
INSERT INTO `tb_node` VALUES (7, '中关村科技园店', '北京市海淀区中关村大街1号', 3, 4, 5, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '科技园区内');
INSERT INTO `tb_node` VALUES (8, '五道口购物中心店', '北京市海淀区成府路35号', 1, 4, 1, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '高校周边商圈');
INSERT INTO `tb_node` VALUES (9, '西红门荟聚店', '北京市大兴区欣宁街15号', 1, 9, 3, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '大型购物中心');
INSERT INTO `tb_node` VALUES (10, '首都机场T3航站楼店', '北京市顺义区首都机场三号航站楼', 5, 8, 2, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '交通枢纽点位');
INSERT INTO `tb_node` VALUES (11, '通州万达店', '北京市通州区新华西街58号', 1, 7, 3, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '副中心商业中心');
INSERT INTO `tb_node` VALUES (12, '房山长阳半岛店', '北京市房山区长阳镇悦盛路6号', 1, 10, 3, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '居民区商圈');
INSERT INTO `tb_node` VALUES (13, '石景山万达店', '北京市石景山区石景山路乙18号', 1, 6, 2, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '区域商业中心');
INSERT INTO `tb_node` VALUES (14, '丰台科技园店', '北京市丰台区南四环西路188号', 3, 5, 5, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '科技园区配套');
INSERT INTO `tb_node` VALUES (15, '颐和园景区店', '北京市海淀区新建宫门路19号', 4, 4, 4, '2025-10-15 10:28:08', '2025-10-15 10:28:08', 'admin', NULL, '著名景区内');

SET FOREIGN_KEY_CHECKS = 1;
