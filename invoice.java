package week03.invoice;

public class invoice {

    private String partNo;
    private String description;
    private int qty;
    private double price;

    public invoice(String partNo, String description, int qty, double price) {
        this.partNo = partNo;
        this.description = description;
        this.qty = qty;
        this.price = price;
    }

    public String getPartNo() {
        return partNo;
    }

    public void setPartNo(String partNo) {
        this.partNo = partNo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
