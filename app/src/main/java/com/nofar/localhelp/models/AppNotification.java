package com.nofar.localhelp.models;
public class AppNotification {
    private String notificationId; // מפתח ראשי ייחודי להתראה
    private String targetUserId; // ה-Id של המשתמש שאליו מיועדת ההתראה
    private String relatedPostId; // ה-Id של הפוסט הקשור להתראה
    private String notificationTitle; // כותרת ההתראה
    private String notificationMessage; // תוכן ההתראה
    private long timestamp; // זמן שליחה
    private boolean isRead; // האם נקראה

    public AppNotification() {}

    public AppNotification(String notificationId, String targetUserId, String relatedPostId,
                           String notificationTitle, String notificationMessage) {
        this.notificationId = notificationId;
        this.targetUserId = targetUserId;
        this.relatedPostId = relatedPostId;
        this.notificationTitle = notificationTitle;
        this.notificationMessage = notificationMessage;
        this.timestamp = System.currentTimeMillis();
        this.isRead = false;
    }

    // Getters and Setters
    public String getNotificationId() { return notificationId; }
    public void setNotificationId(String notificationId) { this.notificationId = notificationId; }

    public String getTargetUserId() { return targetUserId; }
    public void setTargetUserId(String targetUserId) { this.targetUserId = targetUserId; }

    public String getRelatedPostId() { return relatedPostId; }
    public void setRelatedPostId(String relatedPostId) { this.relatedPostId = relatedPostId; }

    public String getNotificationTitle() { return notificationTitle; }
    public void setNotificationTitle(String notificationTitle) { this.notificationTitle = notificationTitle; }

    public String getNotificationMessage() { return notificationMessage; }
    public void setNotificationMessage(String notificationMessage) { this.notificationMessage = notificationMessage; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    @Override
    public String toString() {
        return "AppNotification{" +
                "notificationId='" + notificationId + '\'' +
                ", targetUserId='" + targetUserId + '\'' +
                ", relatedPostId='" + relatedPostId + '\'' +
                ", notificationTitle='" + notificationTitle + '\'' +
                ", notificationMessage='" + notificationMessage + '\'' +
                ", timestamp=" + timestamp +
                ", isRead=" + isRead +
                '}';
    }
}