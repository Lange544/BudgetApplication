package Data;

import java.time.LocalDate;
import java.util.ArrayList;

public class Invoice {
    private int invoiceId;
    private LocalDate invoiceDate;
    private LocalDate dueDate;
    private ArrayList<LineItem> lineItems = new ArrayList<LineItem>();

    public Invoice(int invoiceId, LocalDate invoiceDate, LocalDate dueDate, ArrayList<LineItem> lineItems) {
        this.invoiceId = invoiceId;
        this.invoiceDate = invoiceDate;
        this.dueDate = dueDate;
        this.lineItems = lineItems;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public ArrayList<LineItem> getLineItems() {
        return lineItems;
    }

    public void setLineItems(ArrayList<LineItem> lineItems) {
        this.lineItems = lineItems;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId=" + invoiceId +
                ", invoiceDate=" + invoiceDate +
                ", dueDate=" + dueDate +
                ", lineItems=" + lineItems +
                '}';
    }

    public String toShortString() {
        return "invoiceId=" + invoiceId +
                ", invoiceDate=" + invoiceDate +
                ", dueDate=" + dueDate;
    }
}
