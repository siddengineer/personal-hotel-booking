package com.potli.service;

import com.potli.model.MenuItem;
import com.potli.repository.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class MenuItemService {

    private final MenuItemRepository repository;

    public MenuItemService(MenuItemRepository repository) {
        this.repository = repository;
    }

    public List<MenuItem> getAllAvailable() {
        return repository.findByIsAvailableTrueOrderByCategoryAscDisplayOrderAsc();
    }

    public List<MenuItem> getByCategory(MenuItem.Category category) {
        return repository.findByCategoryAndIsAvailableTrueOrderByDisplayOrderAsc(category);
    }

    public List<MenuItem> getBuffetItems() {
        return repository.findByIsBuffetItemTrueAndIsAvailableTrue();
    }

    public List<MenuItem> getJainItems() {
        return repository.findByIsJainFriendlyTrueAndIsAvailableTrue();
    }

    public List<MenuItem> search(String query) {
        return repository.findByNameContainingIgnoreCaseAndIsAvailableTrue(query);
    }

    public Map<String, List<MenuItem>> getGroupedByCategory() {
        return getAllAvailable().stream()
                .collect(Collectors.groupingBy(item -> item.getCategory().name()));
    }

    @Transactional
    public MenuItem save(MenuItem item) {
        return repository.save(item);
    }

    @Transactional
    public void toggleAvailability(Long id) {
        repository.findById(id).ifPresent(item -> {
            item.setIsAvailable(!item.getIsAvailable());
            repository.save(item);
        });
    }
}
