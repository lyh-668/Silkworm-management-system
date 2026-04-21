# 桑蚕管理系统（Vue3 + Spring Boot）

一个不依赖数据库的小体量示例项目，适合课程作业或快速原型。

## 技术栈

- 前端：Vue3 + Vite + Axios
- 后端：Spring Boot 3
- 数据存储：后端内存 List（重启后恢复为初始化示例数据）

## 功能

- 桑园管理：新增、列表
- 蚕批次管理：新增、列表
- 喂养记录管理：新增、列表
- 概览统计：桑园面积、蚕数量、桑叶消耗等

## 目录

- `backend`：Spring Boot API
- `frontend`：Vue3 页面

## 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认地址：`http://localhost:8080`

## 启动前端

```bash
cd frontend
npm install
npm run dev
```

默认地址：`http://localhost:5173`

## API 简要

- `GET /api/fields` / `POST /api/fields`
- `GET /api/batches` / `POST /api/batches`
- `GET /api/feedings` / `POST /api/feedings`
- `GET /api/stats`

## 说明

- 本项目不使用数据库，数据仅存于内存。
- 如需持久化，可后续改为写本地 JSON 文件或接入 MySQL。
