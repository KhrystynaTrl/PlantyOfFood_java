package it.start2impact.model;

import java.util.List;

public class HandleMethods {
    private List<Product> productList;
    private List<User> userList;
    private List<Sale> saleList;

    public HandleMethods(List<Product> productList, List<User> userList, List<Sale> saleList){
        this.productList = productList;
        this.userList = userList;
        this.saleList = saleList;
    }

    public boolean selectInput(int input){
        switch (input){
            case 1:
                showAllProduct();
                break;
            case 2:
                System.out.println("scelta 2");
                break;
            case 3:
                System.out.println("scelta 3");
                break;
            case 4:
                System.out.println("scelta 5");
                break;
            case 0:
                return true;
            default:
                System.out.println("Invalid input");
        }
        return false;
    }

    private void showAllProduct(){
        for(Product product: productList ){
            System.out.println(product.toString());
        }
    }





}
