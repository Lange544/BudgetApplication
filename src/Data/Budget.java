package Data;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public class Budget {
    private String name;
    private LocalDate startDate;
    private double totalIncome;
    private Account account;
    private double needMoney;
    private double wantMoney;
    private double savingMoney;

    // Default Constructor
    public Budget() {
    }

    // Parameterized Constructor
    public Budget(String name, LocalDate startDate, double totalIncome) {
        this.name = name;
        this.startDate = startDate;
        this.totalIncome = totalIncome;
        this.needMoney = this.getNeedMoney();
        this.wantMoney = this.getWantMoney();
        this.savingMoney = this.getSavingMoney();
    }

    public Budget(String name, LocalDate startDate, ArrayList<LineItem> lineItems) {
        this.name = name;
        this.totalIncome = totalIncome;
    }


    // Standard Getters and Setters
    public String getName() {
        return name;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Account getAccount() {
        return account;
    }
    public void setAccount(Account account) {
        this.account = account;
    }


    // Dynamic Getters (No fields needed!)
    public double getNeedMoney() {
        return this.totalIncome * 0.50;
    }

    public double getWantMoney() {
        return this.totalIncome * 0.30;
    }

    public double setWantMoney(double wantMoney) {
        this.wantMoney = wantMoney;
        return wantMoney;
    }

    public double getSavingMoney() {
        return this.totalIncome * 0.20;
    }

    public static Budget getBudget(ArrayList<Budget> list, int index) {
        if (index < 0 || index >= list.size()) {
            System.out.println("Error: Index " + index + " is out of bounds.");
            return null;
        } else {
            return list.get(index);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Budget budget)) return false;
        return Double.compare(totalIncome, budget.totalIncome) == 0 && Objects.equals(name, budget.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, totalIncome);
    }

    @Override
    public String toString() {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        return "Name: " + name + " | " + "Monthly Income: " + currency.format(totalIncome) + " | " + "Starting Date: " + startDate + " | " + "Need Money: " + currency.format(needMoney) + " | " + "Want Money: " + currency.format(wantMoney) + " | " + "Saving Money: " + currency.format(savingMoney);
    }

    public String toShortString() {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        return "Name: " + name + " | " + "Monthly Income: " + currency.format(totalIncome);
    }
}
