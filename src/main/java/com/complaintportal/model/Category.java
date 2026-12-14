package com.complaintportal.model;

public enum Category {
    BUS("Bus", "🚌"),
    CLASSROOM("Classroom", "🏫"),
    LIBRARY("Library", "📚"),
    CANTEEN("Canteen", "🍽️"),
    WIFI("Wi-Fi", "📶"),
    OTHER("Other", "📝");

    private final String label;
    private final String icon;

    Category(String label, String icon) {
        this.label = label;
        this.icon = icon;
    }

    public String getLabel() {
        return label;
    }

    public String getIcon() {
        return icon;
    }
}
