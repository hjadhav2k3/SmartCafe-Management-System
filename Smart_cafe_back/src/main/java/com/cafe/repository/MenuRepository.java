package com.cafe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cafe.entites.Menu;

public interface MenuRepository extends JpaRepository<Menu, Long> {

}
