package com.example.cafe;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/specials")
public class SpecialDishController {

    @Autowired
    private SpecialDishRepository specialDishRepository;

    // CREATE
    @PostMapping("/add")
    public SpecialDish addSpecial(@RequestParam String dishName) {
        SpecialDish special = new SpecialDish();
        special.setDishName(dishName);
        special.setCreatedAt(LocalDateTime.now());
        return specialDishRepository.save(special);
    }

    // READ ALL
    @GetMapping("/all")
    public List<SpecialDish> getAllSpecials() {
        return specialDishRepository.findAll();
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public SpecialDish updateSpecial(
            @PathVariable Long id,
            @RequestParam String dishName
    ) {
        Optional<SpecialDish> optionalSpecial = specialDishRepository.findById(id);
        if(optionalSpecial.isPresent()) {
            SpecialDish special = optionalSpecial.get();
            special.setDishName(dishName);
            return specialDishRepository.save(special);
        } else {
            throw new RuntimeException("Special not found with id: " + id);
        }
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteSpecial(@PathVariable Long id) {
        if(specialDishRepository.existsById(id)) {
            specialDishRepository.deleteById(id);
            return "Special deleted successfully with id: " + id;
        } else {
            return "Special not found with id: " + id;
        }
    }
}