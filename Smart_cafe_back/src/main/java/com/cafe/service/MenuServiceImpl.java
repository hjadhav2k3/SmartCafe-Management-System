package com.cafe.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.cafe.entites.Menu;
import com.cafe.repository.MenuRepository;

import java.util.List;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuRepository menuRepository;

    @Override
    public Menu addMenu(Menu menu) {
        return menuRepository.save(menu);
    }

    @Override
    public List<Menu> getAllMenu() {
        return menuRepository.findAll();
    }

    @Override
    public Menu updateMenu(Long id, Menu updatedMenu) {
        return menuRepository.findById(id).map(menu -> {

            menu.setName(updatedMenu.getName());
            menu.setDescription(updatedMenu.getDescription());
            menu.setPrice(updatedMenu.getPrice());
            menu.setCategory(updatedMenu.getCategory());
            menu.setImageUrl(updatedMenu.getImageUrl());
            menu.setAvailability(updatedMenu.isAvailability());

            return menuRepository.save(menu);

        }).orElse(null);
    }

    @Override
    public String deleteMenu(Long id) {
        if(menuRepository.existsById(id)) {
            menuRepository.deleteById(id);
            return "Menu item deleted";
        }
        return "Menu item not found";
    }
}
