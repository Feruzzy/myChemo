package ng.myChemo.data.models;

public class DispensedDrug {
    private int id;
    private Drug drug;
    private int quantity;
    private int totalPrice;

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Drug getDrug() {
        return drug;
    }

    public void setDrug(Drug drug) {
        this.drug = drug;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }





}
