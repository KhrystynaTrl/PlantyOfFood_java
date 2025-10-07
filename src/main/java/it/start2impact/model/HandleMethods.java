package it.start2impact.model;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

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
            int input = handleNextInt(scanner.nextLine(), scanner);

            switch (input){
                case 1:
                    showAllProduct();

                    break;
                case 2:
                    System.out.println("Insert product id");
                    int productId = handleNextInt(scanner.nextLine(), scanner);
                    System.out.println("Insert user id");
                    int userId = handleNextInt(scanner.nextLine(),scanner);
                    buyProduct(productId,userId);
                    break;
                case 3:
                    System.out.println("Insert sale id to return a product");
                    int saleId = handleNextInt(scanner.nextLine(), scanner);
                    returnProduct(saleId);
                    break;
                case 4:
                    System.out.println("Insert your name");
                    String name = scanner.nextLine();
                    System.out.println("Insert your surname");
                    String surname = scanner.nextLine();
                    System.out.println("Insert your date of birth (dd/MM/yyyy)");
                    Date dateOfBirth = handleNextDate(scanner.nextLine(),scanner);
                    System.out.println("Insert your address");
                    String address = scanner.nextLine();
                    System.out.println("Insert your document number");
                    String document = scanner.nextLine();
                    addUser(name,surname,dateOfBirth,address,document);
                    break;
                case 5:
                    exportAvailableProductFile();
                    break;
                case 0:
                    return true;
                default:
                    System.err.println("Invalid input");
            }

        } catch (InputMismatchException e){
            System.err.println("Please text a valid input");
        }
        return false;
    }

    private void showAllProduct(){
        for(Product product: productList ){
            System.out.println(product.toString());
        }
        System.out.println("These are the products\n");
    }
    private int getMaxIdSale(){
        int maxId = 0;
        for(Sale sale: saleList){
            if(sale.getId() > maxId){
                maxId = sale.getId();
            }
        }
        return maxId;
    }

    private int getMaxIdUser(){
        int maxId = 0;
        for(User user: userList){
            if(user.getId() > maxId){
                maxId = user.getId();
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
                           Sale sale = new Sale(getMaxIdSale()+1, productId,userId);
                           saleList.add(sale);
                           System.out.println("You bought "+product.getName()+"\n");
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
                            System.out.println("Returned product \n");
                            return;
                        }
                    }
                }
            }
            System.err.println("Sale id is not present");
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

    private void addUser(String name, String surname, Date dateOfBirth, String address, String document){
        User user = new User();
        user.setId(getMaxIdUser()+1);
        user.setName(name);
        user.setSurname(surname);
        user.setDateOfBirth(dateOfBirth);
        user.setAddress(address);
        user.setDocument(document);
        userList.add(user);
        System.out.println("User added! \n");
    }

    private void exportAvailableProductFile(){
        SimpleDateFormat sdfPath = new SimpleDateFormat("dd_MM_yyyy", Locale.ITALY);
        SimpleDateFormat sdfWrite = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALY);
        Path newPath = Paths.get("products_"+sdfPath.format(new Date())+".csv");

        try(BufferedWriter writer = Files.newBufferedWriter(newPath)){
            writer.write("ID;Data di inserimento;Nome;Marca;Prezzo;Disponibile\n");
            for (Product product:productList){
                if(product.isAvailable()){
                    writer.append(String.valueOf(product.getId())).append(";")
                            .append(sdfWrite.format(product.getEntryDate())).append(";")
                            .append(product.getName()).append(";")
                            .append(product.getBrand()).append(";")
                            .append(product.getPrice()).append(";")
                            .append(product.isAvailable()?"SI":"NO").append('\n');
                }
            }
            System.out.println("File exported correctly");
        } catch (IOException e){
            System.err.println(e.getMessage());
        }

    }
    private int handleNextInt(String userInput, Scanner scanner){
        try {
            return Integer.parseInt(userInput);
        } catch (NumberFormatException e){
            System.err.println("Invalid input, retry");
            return handleNextInt(scanner.nextLine(), scanner);
        }
    }

    private Date handleNextDate(String userInput, Scanner scanner){
        try{
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALY);
            return sdf.parse(userInput);
        } catch (ParseException e) {
            System.err.println("Invalid date, use dd/MM/yyyy format");
            return handleNextDate(scanner.nextLine(), scanner);
        }
    }
}
