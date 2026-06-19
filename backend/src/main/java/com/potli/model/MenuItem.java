package com.potli.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column
    private Integer priceHalfKg;

    @Column
    private Integer priceFullKg;

    @Column
    private Integer pricePerPiece;

    @Column(nullable = false)
    private Boolean isJainFriendly = false;

    @Column(nullable = false)
    private Boolean isAvailable = true;

    @Column(nullable = false)
    private Boolean isBuffetItem = false;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    private Integer displayOrder;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public MenuItem() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public Integer getPriceHalfKg() { return priceHalfKg; }
    public void setPriceHalfKg(Integer v) { this.priceHalfKg = v; }
    public Integer getPriceFullKg() { return priceFullKg; }
    public void setPriceFullKg(Integer v) { this.priceFullKg = v; }
    public Integer getPricePerPiece() { return pricePerPiece; }
    public void setPricePerPiece(Integer v) { this.pricePerPiece = v; }
    public Boolean getIsJainFriendly() { return isJainFriendly; }
    public void setIsJainFriendly(Boolean v) { this.isJainFriendly = v; }
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean v) { this.isAvailable = v; }
    public Boolean getIsBuffetItem() { return isBuffetItem; }
    public void setIsBuffetItem(Boolean v) { this.isBuffetItem = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { this.description = v; }
    public Integer getDisplayOrder() { return displayOrder; }
    public void setDisplayOrder(Integer v) { this.displayOrder = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime v) { this.updatedAt = v; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MenuItem m = new MenuItem();
        public Builder name(String v)           { m.name = v; return this; }
        public Builder category(Category v)     { m.category = v; return this; }
        public Builder priceHalfKg(Integer v)   { m.priceHalfKg = v; return this; }
        public Builder priceFullKg(Integer v)   { m.priceFullKg = v; return this; }
        public Builder isJainFriendly(boolean v){ m.isJainFriendly = v; return this; }
        public Builder isAvailable(boolean v)   { m.isAvailable = v; return this; }
        public Builder isBuffetItem(boolean v)  { m.isBuffetItem = v; return this; }
        public Builder displayOrder(Integer v)  { m.displayOrder = v; return this; }
        public MenuItem build()                 { return m; }
    }

    public enum Category {
        VEGETABLE, PANEER, BIRYANI, RICE, CHINESE_GRAVY,
        CHINESE_NOODLES, TANDOORI, VEG_STARTERS, SOUP, RAITA, BREADS, SWEET
    }
}
