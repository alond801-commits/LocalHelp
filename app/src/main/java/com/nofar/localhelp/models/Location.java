package com.nofar.localhelp.models;

public class Location {
    private String city;
    private String neighborhood;
    private double latitude;
    private double longitude;

    public Location() {}

    public Location(String city, String neighborhood, double latitude, double longitude) {
        this.city = city;
        this.neighborhood = neighborhood;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters and Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getNeighborhood() { return neighborhood; }
    public void setNeighborhood(String neighborhood) { this.neighborhood = neighborhood; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    @Override
    public String toString() {
        return "Location{" +
                "city='" + city + '\'' +
                ", neighborhood='" + neighborhood + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}