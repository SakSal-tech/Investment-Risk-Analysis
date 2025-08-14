package com.sakhiya.investment.portfoliomanagement.asset;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.sakhiya.investment.portfoliomanagement.Portfolio;
import com.sakhiya.investment.riskmanagement.Risk;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity 
@EntityListeners(AuditingEntityListener.class)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)//All subclasses are stored in one database table. Tells JPA how to map a class hierarchy (parent + subclasses) to database tables
@DiscriminatorColumn(name = "portfolio_type", discriminatorType = DiscriminatorType.STRING) //distinguish. Adds a special column to the table to indicate which subclass a row represents "EQUITY", "BOND", "MIXED".
public class Asset {
    // auto generate primary key
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Assetid; // Unique identifier for the asset (primary key)
    @ManyToOne
    @JoinColumn(name = "portfolio_id")
    @OneToMany(mappedBy = "asset")
    private List<Risk> risks; // An asset has a list of risks
    
    private Portfolio portfolio; // The portfolio this asset belongs to
    private String name; // Name of the asset (e.g., "Apple Inc. Stock")
    private String type; // Type/category of the asset (e.g., equity, bond, real estate)
    private String symbol; // Ticker symbol or unique code (e.g., "AAPL")
    private String description; // Description or details about the asset
    private String market; // Market or exchange where the asset is traded (e.g., NYSE)
    private String currency; // Currency in which the asset is valued (e.g., USD)
    private Double quantity; // Number of units held for this asset
    private Double purchasePrice; // Price at which the asset was purchased
    private Double currentPrice; // Current market price of the asset
    private LocalDate purchaseDate; // Date when the asset was acquired
    private LocalDate maturityDate; // Maturity date (for bonds or time-limited assets)
    private String status; // Status of the asset (e.g., active, sold, matured)

    public Asset() {} // No-arg constructor for JPA

    public Asset(String name, String type, String symbol, String description, String market,
             String currency, Double quantity, Double purchasePrice, Double currentPrice,
             LocalDate purchaseDate, LocalDate maturityDate,  String status) {
        this.name = name;
        this.type = type;
        this.symbol = symbol;
        this.description = description;
        this.market = market;
        this.currency = currency;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.currentPrice = currentPrice;
        this.purchaseDate = purchaseDate;
        this.maturityDate = maturityDate;
        this.status = status;
    }

        public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMarket(String market) {
        this.market = market;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    public void setRiskRating(String riskRating) {
        this.riskRating = riskRating;
    }

    public void setStatus(String status) {
        this.status = status;
    }

        public UUID getAssetid() {
        return Assetid;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getDescription() {
        return description;
    }

    public String getMarket() {
        return market;
    }

    public String getCurrency() {
        return currency;
    }

    public Double getQuantity() {
        return quantity;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }

    public Double getCurrentPrice() {
        return currentPrice;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }


    public String getStatus() {
        return status;
    }
    public List<Risk> getRisks() {
    return risks;
}

    public void setRisks(List<Risk> risks) {
    this.risks = risks;
}

        // toString
    @Override
    public String toString() {
        return "Asset{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", symbol='" + symbol + '\'' +
                ", description='" + description + '\'' +
                ", market='" + market + '\'' +
                ", currency='" + currency + '\'' +
                ", quantity=" + quantity +
                ", purchasePrice=" + purchasePrice +
                ", currentPrice=" + currentPrice +
                ", purchaseDate=" + purchaseDate +
                ", maturityDate=" + maturityDate +
                ", status='" + status + '\'' +
                '}';
    }

    // equals and hashCode
    @Override
    //checks if the current object (this) and the object being compared (o) are the same instance
    // When adding/removing assets in collections like Set or Map (to check for duplicates
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Asset)) return false;
        Asset asset = (Asset) o;
        return Objects.equals(Assetid, asset.Assetid);
    }

    //automatically by Java when you:Add, remove, or look up objects in hash-based collections like HashSet, HashMap, or Hashtable.
    @Override
    public int hashCode() {
        return Objects.hash(Assetid);
    }



}
