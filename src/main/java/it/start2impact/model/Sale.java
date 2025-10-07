package it.start2impact.model;

public class Sale {
    private int id;
    private int productId;
    private int userId;

    public Sale(){

    }

    public Sale(int id, int productId, int userId) {
        this.id = id;
        this.productId = productId;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "id = " + id +
                ", productId = " + productId +
                ", userId = " + userId +
                '}';
    }
}
