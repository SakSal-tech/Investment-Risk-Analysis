package com.sakhiya.investment.portfoliomanagement;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.sakhiya.investment.portfoliomanagement.asset.Asset;

public class BondPortfolio  extends Portfolio{

    private Integer numberOfBonds;
    private Double averageYield; // in %
    private Double duration; // in years, risk measure for bonds
    private Double bondAllocation; // % of total portfolio in bonds
    public BondPortfolio(String portfolioName, UUID clientId, LocalDate createdAt,
            LocalDate updatedAt, String investmentGoal, Double riskLevel, BigDecimal totalValue, List<Asset> assets,
            Integer numberOfBonds, Double averageYield, Double duration, Double bondAllocation) {
        super(portfolioName, clientId, createdAt, updatedAt, investmentGoal, riskLevel, totalValue,
                assets);
        this.numberOfBonds = numberOfBonds;
        this.averageYield = averageYield;
        this.duration = duration;
        this.bondAllocation = bondAllocation;
    }
    public void setNumberOfBonds(Integer numberOfBonds) {
        this.numberOfBonds = numberOfBonds;
    }
    public void setAverageYield(Double averageYield) {
        this.averageYield = averageYield;
    }
    public void setDuration(Double duration) {
        this.duration = duration;
    }
    public void setBondAllocation(Double bondAllocation) {
        this.bondAllocation = bondAllocation;
    }
    public Integer getNumberOfBonds() {
        return numberOfBonds;
    }
    public Double getAverageYield() {
        return averageYield;
    }
    public Double getDuration() {
        return duration;
    }
    public Double getBondAllocation() {
        return bondAllocation;
    }

    


}
