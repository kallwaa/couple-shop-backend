ow I'll generate all the required code:shop05 代码已生成并推送，commit: `df25e0b`

**新增文件：**
- `src/main/java/com/couple/shop/dto/ServiceCountDTO.java`

**修改文件：**
- `ServiceRepository.java` — 新增 3 个 count 方法
- `ServiceService.java` — 新增 `countServices()` 方法
- `ServiceController.java` — 新增 `GET /services/count` 接口

**接口：** `GET /services/count` → `Result<ServiceCountDTO>`
```json
{
  "code": 200,
  "msg": "success",
  "data": {
    "all": 25,
    "onShelf": 18,
    "pending": 3,
    "wonderfulKitchen": 5
  }
}
```