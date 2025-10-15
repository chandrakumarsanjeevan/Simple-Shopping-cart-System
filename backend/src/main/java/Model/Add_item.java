package Model;

public class Add_item {
    private int item_id;;
    private String item_name;
    private int quantity;
    private double price;
    private boolean offer;

    public Add_item() {
    }

    public Add_item(int item_id, String item_name, int quantity, double price, boolean offer) {
        this.item_id = item_id;
        this.item_name = item_name;
        this.quantity = quantity;
        this.price = price;
        this.offer = offer;
    }

    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isOffer() {
        return offer;
    }

    public void setOffer(boolean offer) {
        this.offer = offer;
    }

    public boolean getOffer() {
        return offer;
    }

    public void setOffer(){
        this.offer=true;
    }
}
