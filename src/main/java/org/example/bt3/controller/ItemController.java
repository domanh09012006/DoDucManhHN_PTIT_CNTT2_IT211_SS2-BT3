package org.example.bt3.controller;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private List<Item> items = new ArrayList<>();
    private AtomicLong nextId = new AtomicLong(1);

    // Hỗ trợ XML
    @JacksonXmlRootElement(localName = "item")
    static class Item {

        private Long id;
        private String name;
        private int quantity;

        public Item() {
        }

        public Item(Long id, String name, int quantity) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    // POST tạo item mới
    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {

        item.setId(nextId.getAndIncrement());

        items.add(item);

        // Trả về 201 Created
        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }

    // GET item theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {

        Optional<Item> existingItem = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        // Trả về 404 nếu không tồn tại
        if (existingItem.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(existingItem.get(), HttpStatus.OK);
    }

    // PUT cập nhật item
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(
            @PathVariable Long id,
            @RequestBody Item updatedItem) {

        Optional<Item> existingItem = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        // Trả về 404 nếu item không tồn tại
        if (existingItem.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Item item = existingItem.get();

        item.setName(updatedItem.getName());
        item.setQuantity(updatedItem.getQuantity());

        return new ResponseEntity<>(item, HttpStatus.OK);
    }

    // DELETE item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {

        Optional<Item> existingItem = items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();

        // Trả về 404 nếu item không tồn tại
        if (existingItem.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        items.remove(existingItem.get());

        // Trả về 204 No Content
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}