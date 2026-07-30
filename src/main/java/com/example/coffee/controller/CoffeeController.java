package com.example.coffee.controller;

import com.example.coffee.model.Coffee;
import com.example.coffee.service.CoffeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * ชั้น Controller — หน้าที่เดียวคือ "รับ HTTP request แล้วส่งต่อให้ Service"
 * สังเกตว่าในคลาสนี้ไม่มี List เก็บข้อมูลเลยแม้แต่ตัวเดียว
 *
 * @RestController = @Controller + @ResponseBody
 *                   -> ค่าที่ return จะถูกแปลงเป็น JSON ให้อัตโนมัติ
 * @RequestMapping  = path นำหน้าของทุก endpoint ในคลาสนี้
 */
@RestController
@RequestMapping("/coffees")
public class CoffeeController {

    private final CoffeeService coffeeService;

    // Constructor injection — Spring ส่ง Bean ของ CoffeeService เข้ามาให้เอง
    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    /** 1) GET /coffees — ดูเมนูทั้งหมด */
    @GetMapping
    public List<Coffee> getAll() {
        return coffeeService.findAll();
    }

    /**
     * โบนัส: GET /coffees/search?name=lat
     * ต้องประกาศไว้ "ก่อน" /{id} เพื่อความชัดเจน
     * (Spring จับ path ที่เป็นตัวหนังสือตรง ๆ ก่อน path variable อยู่แล้ว)
     */
    @GetMapping("/search")
    public List<Coffee> search(@RequestParam String name) {
        return coffeeService.searchByName(name);
    }

    /** 2) GET /coffees/{id} — ดูเมนูเดียวตาม id */
    @GetMapping("/{id}")
    public Coffee getById(@PathVariable Long id) {
        return coffeeService.findById(id)
                .orElseThrow(() -> notFound(id));
    }

    /** 3) POST /coffees — เพิ่มเมนูใหม่ ตอบ 201 Created */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Coffee create(@RequestBody Coffee coffee) {
        return coffeeService.create(coffee);
    }

    /** 4) PUT /coffees/{id} — แก้ไขเมนูเดิม */
    @PutMapping("/{id}")
    public Coffee update(@PathVariable Long id, @RequestBody Coffee coffee) {
        return coffeeService.update(id, coffee)
                .orElseThrow(() -> notFound(id));
    }

    /** 5) DELETE /coffees/{id} — ลบเมนู ตอบ 204 No Content */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!coffeeService.delete(id)) {
            throw notFound(id);
        }
    }

    /** โบนัส: หา id ไม่เจอ -> 404 Not Found พร้อมข้อความบอกสาเหตุ */
    private ResponseStatusException notFound(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Coffee not found with id = " + id);
    }
}
