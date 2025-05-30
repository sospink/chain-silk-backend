# 丝源纪-服务端代码

#### 介绍
丝源纪-服务端代码

#### 软件架构
软件架构说明

| 部署系统    | 部署环境 | 部署服务           |
| ----------- | -------- | ------------------ |
| Ubuntu20.04 | Docker   | fisco-silk后端项目 |

#### 环境配置
使用Java 1.8 + Golang 1.21的语言环境，并配置是nvm进行node管理。
1.  Mysql 8.0 
2.  Nacos 2.5
3.  Redis7 
4.  IPFS 0.26
5.  FISCO BCOS 2.9.1 / WeBASE-Front 1.5.4 

#### 使用说明
##### 1.MySQL配置
安装Mysql 8.0创建数据库并运行sql文件，配置主数据库，修改fisco—admin模块的数据库连接池和其他的配置，修改fisco-trace模块的mybatis xml配置

##### 2.Redis配置
安装Redis 7 并配置持久化、密码等其他相关的信息。

##### 3.Nacos配置
安装Docker环境下的Nacos 2.5,同时配置trace命名空间以其他相关的信息，配置到后端项目的fisco-admin和fisco-gateway模块。

##### 4.IPFS配置
安装IPFS 0.26，配置本地的节点信息，修改后端项目的IPFS连接配置信息。

#### 部署过程
部署区块链网络 —— 部署智能合约 —— 部署基础环境 —— 配置后端 —— 启动fisco-admin —— 启动网关服务
