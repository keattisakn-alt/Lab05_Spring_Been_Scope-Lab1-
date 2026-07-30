# Coffee Menu Service — Lab05 (CP353002)

REST API จัดการเมนูร้านกาแฟ เขียนด้วย Spring Boot 3 แยกโค้ดเป็น 3 ชั้น (Model / Service / Controller)
เก็บข้อมูลไว้ใน `List` ใน memory — ยังไม่ใช้ฐานข้อมูล

## โครงสร้างโปรเจกต์

```
src/main/java/com/example/coffee/
├── CoffeeMenuServiceApplication.java   # main() จุดเริ่มต้นแอป
├── model/Coffee.java                   # โครงสร้างข้อมูล (id, name, price)
├── service/CoffeeService.java          # logic + List<Coffee> ใน memory
└── controller/CoffeeController.java    # รับ HTTP request แล้วเรียก Service
```

## วิธีรัน

ต้องมี **Java 17+** และ **Maven**

```bash
mvn spring-boot:run
```

หรือ build เป็น jar แล้วรัน:

```bash
mvn clean package
java -jar target/coffee-menu-service-0.0.1-SNAPSHOT.jar
```

แอปจะรันที่ http://localhost:8080

ตอนเริ่มแอปจะมีข้อมูลตัวอย่างให้ 2 รายการ (Espresso 45.0, Latte 55.0)

## Endpoints

| # | Method | Path | คำอธิบาย | Status ที่ตอบ |
|---|--------|------|----------|---------------|
| 1 | GET | `/coffees` | ดูเมนูทั้งหมด | 200 OK |
| 2 | GET | `/coffees/{id}` | ดูเมนูตาม id | 200 OK / 404 Not Found |
| 3 | POST | `/coffees` | เพิ่มเมนูใหม่ | 201 Created |
| 4 | PUT | `/coffees/{id}` | แก้ไขเมนูตาม id | 200 OK / 404 Not Found |
| 5 | DELETE | `/coffees/{id}` | ลบเมนูตาม id | 204 No Content / 404 Not Found |
| + | GET | `/coffees/search?name=...` | ค้นหาตามชื่อ (โบนัส) | 200 OK |

## ตัวอย่างการเรียกด้วย curl

### 1. ดูเมนูทั้งหมด

```bash
curl http://localhost:8080/coffees
```

```json
[
  { "id": 1, "name": "Espresso", "price": 45.0 },
  { "id": 2, "name": "Latte", "price": 55.0 }
]
```

### 2. ดูเมนูตาม id

```bash
curl http://localhost:8080/coffees/1
```

```json
{ "id": 1, "name": "Espresso", "price": 45.0 }
```

### 3. เพิ่มเมนูใหม่

```bash
curl -X POST http://localhost:8080/coffees \
     -H "Content-Type: application/json" \
     -d '{"name":"Cappuccino","price":60.0}'
```

```json
{ "id": 3, "name": "Cappuccino", "price": 60.0 }
```

### 4. แก้ไขเมนู

```bash
curl -X PUT http://localhost:8080/coffees/2 \
     -H "Content-Type: application/json" \
     -d '{"name":"Latte","price":50.0}'
```

```json
{ "id": 2, "name": "Latte", "price": 50.0 }
```

### 5. ลบเมนู

```bash
curl -i -X DELETE http://localhost:8080/coffees/3
```

```
HTTP/1.1 204 No Content
```

### โบนัส: ค้นหาตามชื่อ

```bash
curl "http://localhost:8080/coffees/search?name=lat"
```

```json
[ { "id": 2, "name": "Latte", "price": 50.0 } ]
```

### โบนัส: หา id ไม่เจอ -> 404

```bash
curl -i http://localhost:8080/coffees/999
```

```
HTTP/1.1 404 Not Found
```

## หมายเหตุ

- ข้อมูลอยู่ใน memory ทั้งหมด **ปิดแอปเมื่อไหร่ข้อมูลหายหมด** เริ่มใหม่จะกลับไปเหลือ 2 รายการเดิม
- ถ้า POST/PUT แล้วได้ error `415 Unsupported Media Type` แปลว่าลืมใส่ header `Content-Type: application/json`
