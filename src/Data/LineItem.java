package Data;

import java.time.LocalDate;

public class LineItem {
    public int id;
    public String description;
    private double amount;
    public LocalDate purchaseDate;

    public LineItem(String description, double amount, LocalDate purchaseDate) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.purchaseDate = purchaseDate;
    }

    public LineItem(String description, double amount) {
        this.description = description;
        this.amount = amount;
        this.purchaseDate = LocalDate.now();
    }

    public LineItem(LineItem lineItem){
        this.id = lineItem.id;
        this.description = lineItem.description;
        this.amount = lineItem.amount;
    }
    
    public LineItem copy(){
        return new LineItem(this);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "LineItem{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", amount=" + amount +
                ", purchaseDate=" + purchaseDate +
                '}';
    }

    public String toShortString(){
        return null;
    }
}
