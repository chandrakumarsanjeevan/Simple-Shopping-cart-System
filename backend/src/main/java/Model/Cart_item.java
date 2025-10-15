package Model;

public class Cart_item {
    private int cart_id;
    private int item_id;
    private int cart_quantity;

    public Cart_item() {
    }

    public Cart_item(int cart_id,int item_id, int cart_quantity) {
        this.cart_id = cart_id;
        this.cart_quantity = cart_quantity;
    }

    public int getCart_id() {
        return cart_id;
    }

    public void setCart_id(int cart_id) {
        this.cart_id = cart_id;
    }
    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public int getCart_quantity() {
        return cart_quantity;
    }

    public void setCart_quantity(int cart_quantity) {
        this.cart_quantity = cart_quantity;
    }
}
