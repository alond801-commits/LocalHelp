package com.nofar.localhelp.models;

public class BorrowRequest {
    private String requestId;
    private String userId;    // מזהה המשתמש שמבקש לשאול
    private String requestedItem;  // שם הכלי/המוצר המבוקש
    private String description;    // פירוט נוסף על הבקשה
    private String dateNeeded;     // התאריך שבו נדרש הכלי (אפשר גם long לתאריך במילישניות)
    private Location location;     // מיקום המבקש
    private boolean isFulfilled;   // האם הבקשה נענתה

    public BorrowRequest() {}

    public BorrowRequest(String requestId, String userId, String requestedItem, String description, String dateNeeded, Location location, boolean isFulfilled) {
        this.requestId = requestId;
        this.userId = userId;
        this.requestedItem = requestedItem;
        this.description = description;
        this.dateNeeded = dateNeeded;
        this.location = location;
        this.isFulfilled = isFulfilled;
    }

    // Getters and Setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRequestedItem() {
        return requestedItem;
    }

    public void setRequestedItem(String requestedItem) {
        this.requestedItem = requestedItem;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDateNeeded() { return dateNeeded; }
    public void setDateNeeded(String dateNeeded) { this.dateNeeded = dateNeeded; }

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }

    public boolean isFulfilled() { return isFulfilled; }
    public void setFulfilled(boolean fulfilled) { isFulfilled = fulfilled; }

    @Override
    public String toString() {
        return "BorrowRequest{" +
                "requestId='" + requestId + '\'' +
                ", userId='" + userId + '\'' +
                ", requestedItem='" + requestedItem + '\'' +
                ", description='" + description + '\'' +
                ", dateNeeded='" + dateNeeded + '\'' +
                ", location=" + location +
                ", isFulfilled=" + isFulfilled +
                '}';
    }
}