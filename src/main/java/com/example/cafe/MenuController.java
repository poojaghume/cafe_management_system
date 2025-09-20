package com.example.cafe;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/menu")
@CrossOrigin
public class MenuController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // CREATE
    @PostMapping("/add")
    public MenuItem addMenuItem(
            @RequestParam String itemName,
            @RequestParam String category,
            @RequestParam Double price,
            @RequestParam(required = false) Boolean dailySpecial) {

        MenuItem item = new MenuItem();
        item.setItemName(itemName);
        item.setCategory(category);
        item.setPrice(price);
        item.setDailySpecial(dailySpecial != null && dailySpecial);
        return menuItemRepository.save(item);
    }


    @GetMapping("/all")
    public List<MenuItem> getAllItems() {
        return menuItemRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getItemById(@PathVariable Long id) {
        return menuItemRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<MenuItem> updateItem(@PathVariable Long id, @RequestBody MenuItem updatedItem) {
        return menuItemRepository.findById(id).map(item -> {
            item.setItemName(updatedItem.getItemName());
            item.setCategory(updatedItem.getCategory());
            item.setPrice(updatedItem.getPrice());
            item.setDailySpecial(updatedItem.getDailySpecial());
            menuItemRepository.save(item);
            return ResponseEntity.ok(item);
        }).orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        return menuItemRepository.findById(id).map(item -> {
            menuItemRepository.delete(item);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
