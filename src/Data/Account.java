package Data;

import java.time.LocalDate;
import java.util.ArrayList;

public class Account {
    private int accountId;
    private String accountName;
    private double accountBalance;
    private ArrayList<Budget> budgets;
    private ArrayList<Invoice> invoices;
    private LocalDate startDate;

    public Account(int accountId, String accountName, double accountBalance, ArrayList<Budget> budgets, ArrayList<Invoice> invoices, LocalDate startDate) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.accountBalance = accountBalance;
        this.budgets = budgets;
        this.invoices = invoices;
        this.startDate = startDate;
    }

    public Account(String accountName, double accountBalance, LocalDate startDate) {
        this.accountName = accountName;
        this.accountBalance = accountBalance;
        this.startDate = startDate;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public ArrayList<Budget> getBudgets() {
        return budgets;
    }

    public void setBudgets(ArrayList<Budget> budgets) {
        this.budgets = budgets;
    }

    public ArrayList<Invoice> getInvoices() {
        return invoices;
    }

    public void setInvoices(ArrayList<Invoice> invoices) {
        this.invoices = invoices;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", accountName='" + accountName + '\'' +
                ", accountBalance=" + accountBalance +
                ", budgets=" + budgets +
                ", invoices=" + invoices +
                ", startDate=" + startDate +
                '}';
    }

    public String toShortString(){
        return accountName + "Balance: " + accountBalance;

    }
}
