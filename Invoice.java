// package week03.invoice;

public class Invoice {
    private String partNumber;
    private String partDesc;
    private Integer quantity;
    private Double pricePerItem;

    public Invoice(String partNumber, String partDesc, Integer quantity, Double pricePerItem) {
        this.partNumber = partNumber;
        this.partDesc = partDesc;
        setQuantity(quantity);
        setPricePerItem(pricePerItem);
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartDesc() {
        return partDesc;
    }

    public void setPartDesc(String partDesc) {
        this.partDesc = partDesc;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = (quantity > 0) ? quantity : 0;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    public void setPricePerItem(double pricePerItem) {
        this.pricePerItem = (pricePerItem > 0) ? pricePerItem : 0;
    }

    public double getInvoiceAmount() {
        return quantity * pricePerItem;
    }

}
