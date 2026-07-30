package com.example.coffee.service;

import com.example.coffee.model.Coffee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * ชั้น Service — เก็บข้อมูล + logic ทั้งหมด
 * Controller "ห้าม" เก็บ List เอง ต้องมาเรียกผ่านคลาสนี้เท่านั้น
 *
 * @Service บอก Spring ให้สร้าง object นี้เป็น Bean เก็บไว้ใน container
 * ค่า default scope ของ Bean คือ singleton = มีตัวเดียวทั้งแอป
 * เพราะฉะนั้น List ข้างในจึงเป็นก้อนเดียวกันที่ทุก request มองเห็นตรงกัน
 */
@Service
public class CoffeeService {

    private final List<Coffee> coffees = new ArrayList<>();

    // ตัวนับ id — AtomicLong ปลอดภัยเมื่อมีหลาย request เข้ามาพร้อมกัน
    private final AtomicLong idSequence = new AtomicLong(0);

    /** ข้อมูลตัวอย่างตอนแอปเริ่มทำงาน (โจทย์ข้อ 3 บังคับให้มีอย่างน้อย 2 รายการ) */
    public CoffeeService() {
        create(new Coffee(null, "Espresso", 45.0));
        create(new Coffee(null, "Latte", 55.0));
    }

    /** GET /coffees */
    public List<Coffee> findAll() {
        return new ArrayList<>(coffees); // คืน copy กัน caller ไปแก้ list จริง
    }

    /** GET /coffees/{id} — คืน Optional เพื่อให้ Controller ตัดสินใจเองว่าจะตอบ 404 ยังไง */
    public Optional<Coffee> findById(Long id) {
        return coffees.stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst();
    }

    /** POST /coffees — gen id ต่อจากตัวสุดท้ายเสมอ ป้องกัน id ซ้ำ */
    public Coffee create(Coffee coffee) {
        coffee.setId(idSequence.incrementAndGet());
        coffees.add(coffee);
        return coffee;
    }

    /** PUT /coffees/{id} — แก้ของเดิม โดย id ไม่เปลี่ยน */
    public Optional<Coffee> update(Long id, Coffee updated) {
        return findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setPrice(updated.getPrice());
            return existing;
        });
    }

    /** DELETE /coffees/{id} — คืน true ถ้าลบสำเร็จ, false ถ้าไม่เจอ id */
    public boolean delete(Long id) {
        return coffees.removeIf(coffee -> coffee.getId().equals(id));
    }

    /** โบนัส: GET /coffees/search?name=... ค้นแบบไม่สนตัวพิมพ์เล็ก-ใหญ่ */
    public List<Coffee> searchByName(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return coffees.stream()
                .filter(coffee -> coffee.getName().toLowerCase().contains(lowerKeyword))
                .toList();
    }
}
