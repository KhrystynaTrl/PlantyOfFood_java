package it.start2impact.model;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class HandleMethods {
    private final List<Product> productList;
    private final List<User> userList;
    private final List<Sale> saleList;

    public HandleMethods(List<Product> productList, List<User> userList, List<Sale> saleList){
        this.productList = productList;
        this.userList = userList;
        this.saleList = saleList;
    }

    public boolean selectInput(Scanner scanner){
        try{
            int input = scanner.nextInt();

            switch (input){
                case 1:
                    showAllProduct();
                    break;
                case 2:
                    System.out.println("Insert product id");
                    int productId = scanner.nextInt();
                    System.out.println("Insert user id");
                    int userId = scanner.nextInt();
                    buyProduct(productId,userId);
                    break;
                case 3:
                    System.out.println("Insert sale id to return a product");
                    int saleId = scanner.nextInt();
                    returnProduct(saleId);
                    break;
                case 4:
                    System.out.println("scelta 5");
                    break;
                case 0:
                    return true;
                default:
                    System.out.println("Invalid input");
            }

        } catch (InputMismatchException e){
            System.err.println("Please text a valid id number");
            scanner.nextLine();
        }
        return false;
    }

    private void showAllProduct(){
        for(Product product: productList ){
            System.out.println(product.toString());
        }
    }
    private int getMaxId(){
        int maxId = 0;
        for(Sale sale: saleList){
            if(sale.getId() > maxId){
                maxId = sale.getId();
            }
        }
        return maxId;
    }

    private void buyProduct(int productId, int userId){
        try {
            for(User user : userList){
                if(user.getId() == userId){
                    for(Product product : productList){
                       if(product.getId() == productId && product.isAvailable()){
                           product.setAvailable(false);
                           Sale sale = new Sale(getMaxId()+1, productId,userId);
                           saleList.add(sale);
                           return;
                       }
                   }
                    System.out.println("Product not available \n");
                    return;
                }
            }
            System.out.println("User id is not present \n");
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

    private void returnProduct(int saleId){
        try {
            for (Sale sale : saleList){
                if (sale.getId() == saleId){
                    saleList.remove(sale);
                    int productId = sale.getProductId();
                    for(Product product:productList){
                        if(product.getId() == productId){
                            product.setAvailable(true);
                            return;
                        }
                    }
                }
            }
            System.out.println("Sale id is not present");
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }


}
