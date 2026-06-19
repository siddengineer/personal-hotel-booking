package com.potli.repository;

import com.potli.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByCategoryAndIsAvailableTrueOrderByDisplayOrderAsc(MenuItem.Category category);

    List<MenuItem> findByIsAvailableTrueOrderByCategoryAscDisplayOrderAsc();

    List<MenuItem> findByIsBuffetItemTrueAndIsAvailableTrue();

    List<MenuItem> findByIsJainFriendlyTrueAndIsAvailableTrue();

    List<MenuItem> findByNameContainingIgnoreCaseAndIsAvailableTrue(String name);
}
