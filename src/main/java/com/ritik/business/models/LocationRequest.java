package com.ritik.business.models;

import java.math.BigDecimal;

public class LocationRequest {

    private BigDecimal latitude;
    private BigDecimal longitude;

    // Default constructor
    public LocationRequest() {}

    // Parameterized constructor
    public LocationRequest(BigDecimal latitude, BigDecimal longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getters and Setters
    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }
}
