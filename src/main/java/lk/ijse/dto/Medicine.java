package lk.ijse.dto;

import java.math.BigDecimal;

public class Medicine {
    private int id;
    private String name;
    private BigDecimal unitPrice;
    private int stockQuantity;

    public Medicine() {}

    public Medicine(int id, String name, BigDecimal unitPrice, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    public Medicine(String name, BigDecimal unitPrice, int stockQuantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    @Override
    public String toString() {
        return "Medicine[ID=" + id + ", Name=" + name + ", Price=" + unitPrice + ", Stock=" + stockQuantity + "]";
    }
}