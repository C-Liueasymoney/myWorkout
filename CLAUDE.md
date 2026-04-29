# MyWorkout 个人运动健康管理系统 - 开发指南

## 1. 项目概述
* **项目用途**：一个集中化的个人健康管理系统，用于记录、追踪和分析用户的运动数据、身体指标（如体重、BMI、体脂等）以及饮食情况。
* **目标用户**：追求健康生活、需要记录运动和身体数据的个人用户（v1.0前为单机单用户模式）。
* **核心价值**：通过数据量化身体变化，辅助达成减脂或增肌目标。未来版本计划引入大模型（Spring AI），通过用户数据智能生成个性化的健身、运动及饮食计划。

## 2. 技术栈
* **后端语言**：Java 21
* **后端框架**：Spring Boot 3.x + MyBatis-Plus (持久层) + Spring Web (RESTful API) + 后续接入 Spring AI
* **前端框架**：Vue 3 + Vite + Element Plus (UI组件库) + Axios (网络请求)
* **数据库**：MySQL 8.0
* **工具链**：Maven (后端构建) + npm/pnpm (前端构建) + Git (版本控制)

## 3. 开发规范
* **代码风格**：
  * **后端**：遵循标准的 Java 编码规范。使用 RESTful 风格的接口设计，接口返回统一的 JSON 包装格式（包含 code, message, data）。
  * **前端**：遵循 Vue 官方风格指南，组件名采用多单词组合（PascalCase），注重组件的复用性与职责单一。
* **命名规定**：
  * **数据库**：表名和字段名统一使用全小写下划线命名法 (`snake_case`)，如 `user_metrics_log`。
  * **Java 代码**：类名使用大驼峰 (`PascalCase`)，方法名和变量名使用小驼峰 (`camelCase`)，常量使用全大写加下划线 (`UPPER_SNAKE_CASE`)。MyBatis-Plus 会自动处理驼峰与下划线的映射。
* **Git 提交规范 (Commit Message)**：
  建议遵循 Angular 规范，格式为 `<type>: <subject>`，常用 type 如下：
  * `feat`: 新增功能 (Feature)
  * `fix`: 修复 Bug
  * `docs`: 文档修改
  * `style`: 代码格式修改（不影响逻辑）
  * `refactor`: 重构代码
  * `chore`: 构建过程或辅助工具的变动
* **Git 管理**：
  * `main` 分支作为稳定的主干分支。
  * 日常开发尽量在独立的 `feature/xxx` 分支上进行，确认无误后再合并入主干。

## 4. 项目结构
由于本项目采用前后端分离的架构，目录组织如下：

### 4.1 目录组织方式
* **后端工程目录**：`/Users/liuchong/Desktop/java/myWorkout/myWorkoutJavaProject/myWorkout`
  * 存放所有 Java 后端代码、Maven 配置文件 (`pom.xml`)。
* **前端工程目录**：`/Users/liuchong/Desktop/java/myWorkout/myWorkoutVue`
  * 存放所有 Vue 前端代码及前端依赖。
* **文档目录**：`docs/` (位于后端工程根目录下)
  * 存放所有需求和设计相关的 Markdown 沉淀文档。

### 4.2 关键文件与位置
* **`docs文件夹下存放`**：产品需求文档，记录各版本的规划与具体业务需求。 开发详细设计文档，包含数据库 DDL、API 接口定义以及核心业务逻辑。后续开发时需要时刻参考并维护这两个文档。
* **`CLAUDE.md`**：本文件，AI 助手的全局指导原则与项目规范总览。
