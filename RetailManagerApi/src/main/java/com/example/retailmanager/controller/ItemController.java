package com.example.retailmanager.controller;

import com.example.retailmanager.model.Item;
import com.example.retailmanager.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item> getAll() {
        return itemService.findAll();
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return itemService.create(item);
    }
}
