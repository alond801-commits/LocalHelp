package com.nofar.localhelp.models;

public class Item {
    private String itemId;
    private String ownerId;      // מזהה המשתמש שמשאיל את המוצר
    private String name;         // שם המוצר (למשל: מקדחה, סולם)
    private String description;  // תיאור המוצר
    private String category;     // קטגוריה
    private String imageUrl;     // קישור לתמונה
    private Location location;   // מיקום המוצר
    private boolean isAvailable; // האם פנוי כרגע להשאלה

    public Item() {}

    public Item(String itemId, String ownerId, String name, String description, String category, String imageUrl, Location location) {
        this.itemId = itemId;
        this.ownerId = ownerId;
        this.name = name;
        this.description = description;
        this.category = category;
        this.imageUrl = imageUrl;
        this.location = location;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "Item{" +
                "itemId='" + itemId + '\'' +
                ", ownerId='" + ownerId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", location=" + location +
                ", isAvailable=" + isAvailable +
                '}';
    }
}