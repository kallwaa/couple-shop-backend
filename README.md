# couple-shop-backend

情侣商城后端，基于 Spring Boot 3.2.4 + JPA + H2

## 技术栈

- Spring Boot 3.2.4
- Spring Data JPA
- H2 Database（文件数据库）
- Maven

## 快速启动

```bash
mvn spring-boot:run
```

访问 http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:file:./data/coupledb`)

## API 列表

### 用户
- `POST /users/login` - 登录
- `GET /users` - 获取所有用户
- `GET /users/{id}` - 获取用户
- `POST /users/{id}/wallet/add` - 增加余额
- `POST /users/{id}/wallet/deduct` - 扣除余额
- `GET /users/{id}/wallet/records` - 获取钱包记录

### 美食店
- `GET /food-shops` - 所有美食店
- `GET /food-shops/visited` - 已访问
- `GET /food-shops/unvisited` - 未访问
- `POST /food-shops` - 创建
- `PUT /food-shops/{id}` - 更新
- `DELETE /food-shops/{id}` - 删除

### 娱乐记录
- `GET /entertainment` - 所有记录
- `GET /entertainment/visited` - 已访问
- `GET /entertainment/unvisited` - 未访问
- `POST /entertainment` - 创建
- `PUT /entertainment/{id}` - 更新
- `DELETE /entertainment/{id}` - 删除

### 银行/奖惩
- `GET /bank/configs` - 所有配置
- `POST /bank/configs` - 创建配置
- `POST /bank/reward` - 奖励
- `POST /bank/fine` - 罚款

### 服务
- `GET /services` - 所有服务
- `POST /services` - 发布服务
- `POST /services/{id}/review` - 审核服务
- `PUT /services/{id}/shelf` - 上下架

### 零食
- `GET /snacks/items` - 所有商品
- `POST /snacks/items` - 创建商品
- `POST /snacks/orders` - 下单

## 数据库

H2 文件数据库，位于 `./data/coupledb`
