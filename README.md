# 仓库管理系统 - SpringBoot + Thymeleaf全栈项目

## 项目简介

基于SpringBoot + MyBatisPlus + Thymeleaf + Shiro安全框架构建的仓库管理系统，支持库存管理、入库出库、权限控制等功能。

## 技术栈

Spring Boot, MyBatisPlus, Thymeleaf, MySQL, Shiro, Maven, Bootstrap, jQuery, FastDFS

## 功能列表

- 用户登录与Shiro权限管理
- 仓库库存CRUD管理
- 入库/出库操作与记录
- FastDFS分布式文件存储集成
- Swagger API接口文档
- Thymeleaf模板引擎页面渲染

## 运行说明

1. 导入db_warehouse.sql到MySQL
2. 配置FastDFS文件服务器（可选）
3. IDEA打开项目，运行SpringBoot主类
4. 访问 http://localhost:8080

## 项目结构

```
├── src/            # 源代码目录
├── web/            # Web资源（如适用）
├── sql/            # 数据库SQL脚本
├── pom.xml         # Maven配置（如适用）
└── README.md       # 项目说明
```

## 作者

- 张宸鸣 (MrZhang3650)
- 重庆财经学院 软件工程专业 2026届

## 许可

本项目仅用于学习交流目的。
