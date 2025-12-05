package com.cafe.controller;

import com.cafe.entites.Menu;
import com.cafe.service.MenuService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // Get all menu items
    @GetMapping
    public List<Menu> getAllMenu() {
        return menuService.getAllMenu();
    }

    // Add new menu item
    @PostMapping
    public Menu addMenu(@RequestBody Menu menu) {
        return menuService.addMenu(menu);
    }

    // Update menu item
    @PutMapping("/{id}")
    public Menu updateMenu(@PathVariable Long id, @RequestBody Menu menu) {
        return menuService.updateMenu(id, menu);
    }

    // Delete menu item
    @DeleteMapping("/{id}")
    public String deleteMenu(@PathVariable Long id) {
        return menuService.deleteMenu(id);
    }
}
