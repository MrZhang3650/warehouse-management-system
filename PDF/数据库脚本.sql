DROP TABLE IF EXISTS `usertail`;
CREATE TABLE `usertail`  (
                             `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                             `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户姓名',
                             `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '手机号',
                             `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
                             `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '收货地址',
                             `storeId` int(11) DEFAULT NULL COMMENT '所属门店',
                             `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'T' COMMENT '默认为T',
                             PRIMARY KEY (`id`) USING BTREE
) ;

DROP TABLE IF EXISTS `manager`;
CREATE TABLE `manager`  (
                            `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
                            `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '名字',
                            `password` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
                            `role_id` int(11) DEFAULT 2 COMMENT '角色 0超级管理员，1管理员，2普通账号',
                            `isValid` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT 'Y' COMMENT '是否有效，Y有效，其他无效',
                            PRIMARY KEY (`id`) USING BTREE
);
INSERT INTO `manager` VALUES (1, 'sa', '123456', 0, 'Y');

DROP TABLE IF EXISTS `store`;
CREATE TABLE `store`  (
                          `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                          `storeNo` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '门店编号',
                          `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '门店名称',
                          `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '门店地址',
                          `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'T' COMMENT '默认为T',
                          PRIMARY KEY (`id`) USING BTREE
);

DROP TABLE IF EXISTS `product`;
CREATE TABLE `product`  (
                            `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                            `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '商品名称',
                            `brief` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '商品简介',
                            `detail` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '商品详情',
                            `price` int(10) NOT NULL DEFAULT 100 COMMENT '价格/分',
                            `number` int(11) NOT NULL DEFAULT 5000 COMMENT '库存数量',
                            `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'T' COMMENT '默认为T',
                            PRIMARY KEY (`id`) USING BTREE
) ;

DROP TABLE IF EXISTS `userorder`;
CREATE TABLE `userorder`  (
                              `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
                              `order_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
                              `userid` int(11) DEFAULT NULL COMMENT '客户id',
                              `money` int(10) DEFAULT 100 COMMENT '支付金额/分',
                              `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '收货地址',
                              `createTime` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
                              `status` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'N' COMMENT '订单状态，默认为N，表示未支付，F，表示取消，Y表示已支付',
                              PRIMARY KEY (`id`) USING BTREE
) ;

DROP TABLE IF EXISTS `detail`;
CREATE TABLE `detail`  (
                           `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
                           `orderId` int(11) DEFAULT NULL COMMENT '订单id',
                           `userId` int(11) NOT NULL COMMENT '客户id',
                           `productId` int(11) DEFAULT NULL COMMENT '商品id',
                           `quantity` int(11) NOT NULL DEFAULT 1 COMMENT '购买数量',
                           PRIMARY KEY (`id`) USING BTREE
) ;

DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
                         `id` int(11) NOT NULL,
                         `menuCode` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单编码',
                         `menuName` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单名字',
                         `menuLevel` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单级别',
                         `menuParentCode` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单的父code',
                         `menuClick` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '点击触发的函数',
                         `menuRight` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '权限 0超级管理员，1表示管理员，2表示普通用户，可以用逗号组合使用',
                         `menuComponent` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
                         `menuIcon` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
                         PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;


INSERT INTO `menu` VALUES (1, '001', '门店管理', '1', NULL, 'Store', '0,1,2', 'store/StoreManage.vue', 'el-icon-location');
INSERT INTO `menu` VALUES (2, '002', '商品管理', '1', NULL, 'Product', '0,1,2', 'product/ProductManage.vue', 'el-icon-shopping-bag-1');
INSERT INTO `menu` VALUES (3, '003', '订单管理', '1', NULL, 'Userorder', '0,1', 'userorder/UserorderManage.vue', 'el-icon-tickets');
INSERT INTO `menu` VALUES (4, '004', '订单详情', '1', NULL, 'Detail', '0,1', 'detail/DetailManage.vue', 'el-icon-document-checked');
INSERT INTO `menu` VALUES (5, '005', '客户管理', '1', NULL, 'Usertail', '0,1', 'usertail/UsertailManage.vue', 'el-icon-user\r\nel-icon-user');
INSERT INTO `menu` VALUES (6, '006', '管理员管理', '1', NULL, 'Manager', '0', 'manager/ManagerManage.vue', 'el-icon-s-custom');
INSERT INTO `menu` VALUES (7, '007', '管理员权限', '1', NULL, 'Menu', '0', 'manager/MenuManage.vue', 'el-icon-s-tools');