package com.krelixir.rewardsservice.dto;

import com.krelixir.rewardsservice.model.EntityDetail;

import java.util.List;
public class Breakdown {
    private int hotelsPoints;
    private List<EntityDetail> hotelsDetails;
    private int restaurantsPoints;
    private List<EntityDetail> restaurantsDetails;
    private int casinosPoints;
    private List<EntityDetail> casinosDetails;
    private int totalPoints;

    public int getHotelsPoints() {
        return hotelsPoints;
    }

    public void setHotelsPoints(int hotelsPoints) {
        this.hotelsPoints = hotelsPoints;
    }

    public List<EntityDetail> getHotelsDetails() {
        return hotelsDetails;
    }

    public void setHotelsDetails(List<EntityDetail> hotelsDetails) {
        this.hotelsDetails = hotelsDetails;
    }

    public int getRestaurantsPoints() {
        return restaurantsPoints;
    }

    public void setRestaurantsPoints(int restaurantsPoints) {
        this.restaurantsPoints = restaurantsPoints;
    }

    public List<EntityDetail> getRestaurantsDetails() {
        return restaurantsDetails;
    }

    public void setRestaurantsDetails(List<EntityDetail> restaurantsDetails) {
        this.restaurantsDetails = restaurantsDetails;
    }

    public int getCasinosPoints() {
        return casinosPoints;
    }

    public void setCasinosPoints(int casinosPoints) {
        this.casinosPoints = casinosPoints;
    }

    public List<EntityDetail> getCasinosDetails() {
        return casinosDetails;
    }

    public void setCasinosDetails(List<EntityDetail> casinosDetails) {
        this.casinosDetails = casinosDetails;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }
}

