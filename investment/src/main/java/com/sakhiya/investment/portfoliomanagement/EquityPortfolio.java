package com.sakhiya.investment.portfoliomanagement;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.sakhiya.investment.portfoliomanagement.asset.Asset;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("EQUITY")
public class EquityPortfolio extends Portfolio{
    private Integer numberOfStocks;
    private Double averageDividendYield;
    private Double equityAllocation;
    

    public EquityPortfolio( String portfolioName, UUID clientId, LocalDate createdAt,
            LocalDate updatedAt, String investmentGoal, Double riskLevel, BigDecimal totalValue, List<Asset> assets,
            Integer numberOfStocks, Double averageDividendYield, Double equityAllocation) {
        super(portfolioName, clientId, createdAt, updatedAt, investmentGoal, riskLevel, totalValue,
                assets);
        this.numberOfStocks = numberOfStocks;
        this.averageDividendYield = averageDividendYield;
        this.equityAllocation = equityAllocation;
    }

    public void setNumberOfStocks(Integer numberOfStocks) {
        this.numberOfStocks = numberOfStocks;
    }
    public void setAverageDividendYield(Double averageDividendYield) {
        this.averageDividendYield = averageDividendYield;
    }
    public void setEquityAllocation(Double equityAllocation) {
        this.equityAllocation = equityAllocation;
    }


     public Integer getNumberOfStocks() {
        return numberOfStocks;
    }

    public Double getAverageDividendYield() {
        return averageDividendYield;
    }

    public Double getEquityAllocation() {
        return equityAllocation;
    }






}
