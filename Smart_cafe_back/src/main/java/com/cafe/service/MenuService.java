package com.cafe.service;

import java.util.List;
import com.cafe.entites.Menu;

public interface MenuService {

    Menu addMenu(Menu menu);

    List<Menu> getAllMenu();

    Menu updateMenu(Long id, Menu updatedMenu);

    String deleteMenu(Long id);
}
