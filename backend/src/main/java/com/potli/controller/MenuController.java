package com.potli.controller;

import com.potli.dto.ApiResponse;
import com.potli.model.MenuItem;
import com.potli.service.MenuItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuItemService menuItemService;

    public MenuController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, List<MenuItem>>>> getFullMenu() {
        return ResponseEntity.ok(ApiResponse.success("Menu", menuItemService.getGroupedByCategory()));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<MenuItem>>> getByCategory(@PathVariable MenuItem.Category category) {
        return ResponseEntity.ok(ApiResponse.success("Category items", menuItemService.getByCategory(category)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<MenuItem>>> search(@RequestParam String q) {
        return ResponseEntity.ok(ApiResponse.success("Search results", menuItemService.search(q)));
    }

    @GetMapping("/buffet")
    public ResponseEntity<ApiResponse<List<MenuItem>>> getBuffetItems() {
        return ResponseEntity.ok(ApiResponse.success("Buffet items", menuItemService.getBuffetItems()));
    }

    @GetMapping("/jain")
    public ResponseEntity<ApiResponse<List<MenuItem>>> getJainItems() {
        return ResponseEntity.ok(ApiResponse.success("Jain items", menuItemService.getJainItems()));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<MenuItem>> saveItem(@RequestBody MenuItem item) {
        return ResponseEntity.ok(ApiResponse.success("Item saved", menuItemService.save(item)));
    }

    @PatchMapping("/{id}/toggle")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> toggleItem(@PathVariable Long id) {
        menuItemService.toggleAvailability(id);
        return ResponseEntity.ok(ApiResponse.success("Availability toggled"));
    }
}
