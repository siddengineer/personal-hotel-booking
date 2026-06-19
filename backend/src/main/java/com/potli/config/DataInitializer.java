package com.potli.config;

import com.potli.model.AdminUser;
import com.potli.model.MenuItem;
import com.potli.repository.AdminUserRepository;
import com.potli.repository.MenuItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final AdminUserRepository adminRepo;
    private final MenuItemRepository menuRepo;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(AdminUserRepository adminRepo, MenuItemRepository menuRepo, PasswordEncoder passwordEncoder) {
        this.adminRepo       = adminRepo;
        this.menuRepo        = menuRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public CommandLineRunner seedData() {
        return args -> { seedAdmin(); seedMenu(); };
    }

    private void seedAdmin() {
        if (!adminRepo.existsByUsername("admin")) {
            AdminUser admin = new AdminUser();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode("potli@admin2026"));
            admin.setFullName("Potli Admin");
            admin.setEmail("admin@potli.in");
            admin.setRole(AdminUser.Role.ADMIN);
            adminRepo.save(admin);
            log.info("Default admin created. Username: admin | Password: potli@admin2026");
        }
        if (!adminRepo.existsByUsername("staff")) {
            AdminUser staff = new AdminUser();
            staff.setUsername("staff");
            staff.setPasswordHash(passwordEncoder.encode("potli@staff2026"));
            staff.setFullName("Potli Staff");
            staff.setRole(AdminUser.Role.STAFF);
            adminRepo.save(staff);
        }
    }

    private void seedMenu() {
        if (menuRepo.count() > 0) return;
        log.info("Seeding menu items...");
        List<MenuItem> items = List.of(
            item("Aloo Matar", MenuItem.Category.VEGETABLE, 190, 360, true, true, 1),
            item("Aloo Gobi Masala", MenuItem.Category.VEGETABLE, 190, 360, true, true, 2),
            item("Gobi Masala", MenuItem.Category.VEGETABLE, 190, 360, true, true, 3),
            item("Chana Masala", MenuItem.Category.VEGETABLE, 190, 360, true, true, 4),
            item("Mix Veg", MenuItem.Category.VEGETABLE, 190, 360, true, true, 5),
            item("Dal Fry", MenuItem.Category.VEGETABLE, 190, 360, true, true, 6),
            item("Dal Tadka", MenuItem.Category.VEGETABLE, 190, 360, true, true, 7),
            item("Veg Makhani", MenuItem.Category.VEGETABLE, 200, 380, true, true, 8),
            item("Paneer Butter Masala", MenuItem.Category.PANEER, 210, 390, true, true, 1),
            item("Shahi Paneer", MenuItem.Category.PANEER, 220, 390, true, true, 2),
            item("Palak Paneer", MenuItem.Category.PANEER, 210, 390, false, true, 3),
            item("Mutter Paneer", MenuItem.Category.PANEER, 210, 390, true, true, 4),
            item("Paneer Tikka Masala", MenuItem.Category.PANEER, 210, 390, true, true, 5),
            item("Kaju Paneer Masala", MenuItem.Category.PANEER, 260, 490, true, true, 6),
            item("Malai Kofta", MenuItem.Category.PANEER, 220, 390, true, true, 7),
            item("Veg Biryani", MenuItem.Category.BIRYANI, 200, 380, false, true, 1),
            item("Paneer Green Peas Biryani", MenuItem.Category.BIRYANI, 210, 400, true, true, 2),
            item("Plain Rice", MenuItem.Category.RICE, 150, 280, true, true, 1),
            item("Jeera Rice", MenuItem.Category.RICE, 190, 360, true, true, 2),
            item("Dal Khichdi", MenuItem.Category.RICE, 190, 360, true, true, 3),
            item("Veg Pulao", MenuItem.Category.RICE, 200, 380, true, true, 4),
            item("Veg Manchurian Gravy", MenuItem.Category.CHINESE_GRAVY, 190, 360, false, true, 1),
            item("Gobi Manchurian Gravy", MenuItem.Category.CHINESE_GRAVY, 190, 360, false, true, 2),
            item("Sweet Corn Veg Soup", MenuItem.Category.SOUP, null, null, false, true, 1),
            item("Hot & Sour Veg Soup", MenuItem.Category.SOUP, null, null, false, true, 2),
            item("Veg Manchow Soup", MenuItem.Category.SOUP, null, null, false, true, 3),
            item("Gulab Jamun", MenuItem.Category.SWEET, null, null, true, true, 1),
            item("Jalebi", MenuItem.Category.SWEET, null, null, true, true, 2),
            item("Gajar Halwa", MenuItem.Category.SWEET, null, null, true, true, 3),
            item("Roti (Wheat)", MenuItem.Category.BREADS, null, null, true, true, 1),
            item("Butter Naan", MenuItem.Category.BREADS, null, null, true, true, 2),
            item("Garlic Naan", MenuItem.Category.BREADS, null, null, true, true, 3),
            item("Mixed Raita", MenuItem.Category.RAITA, null, null, true, true, 1),
            item("Boondi Raita", MenuItem.Category.RAITA, null, null, true, true, 2),
            item("Green Salad", MenuItem.Category.RAITA, null, null, true, true, 3)
        );
        menuRepo.saveAll(items);
        log.info("Seeded {} menu items.", items.size());
    }

    private MenuItem item(String name, MenuItem.Category cat, Integer halfKg, Integer fullKg,
                          boolean jain, boolean buffet, int order) {
        MenuItem m = new MenuItem();
        m.setName(name);
        m.setCategory(cat);
        m.setPriceHalfKg(halfKg);
        m.setPriceFullKg(fullKg);
        m.setIsJainFriendly(jain);
        m.setIsAvailable(true);
        m.setIsBuffetItem(buffet);
        m.setDisplayOrder(order);
        return m;
    }
}
