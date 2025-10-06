package it.start2impact;

import it.start2impact.model.HandleMethods;
import it.start2impact.model.Product;
import it.start2impact.model.Sale;
import it.start2impact.model.User;
import it.start2impact.services.ReadFileCsv;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        List<User> userList = new ArrayList<>();
        List<Product> productList = new ArrayList<>();
        List<Sale> saleList = new ArrayList<>();
        startUp(userList,productList,saleList);
        HandleMethods handler = new HandleMethods(productList,userList,saleList);

        try(Scanner scanner = new Scanner(System.in)){
            boolean stop = false;
            int input;
            do{
                printMenu();
                input = scanner.nextInt();
                scanner.nextLine();
                stop = handler.selectInput(input,scanner);
            }
            while (!stop);

        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    private static void startUp(List<User> userList, List<Product> productList, List<Sale> saleList) {
        try {
            userList.addAll(ReadFileCsv.readUserCsv());
            productList.addAll(ReadFileCsv.readProductsCsv());
            saleList.addAll(ReadFileCsv.readSalesCsv());
        }catch (IOException e){
            throw new RuntimeException("Impossible read the file");
        } catch (ParseException | IllegalArgumentException e) {
            throw new RuntimeException("Check your data");
        } catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("1. View all products");
        System.out.println("2. Buy a product");
        System.out.println("3. Return a product");
        System.out.println("4. Add new product");
        System.out.println("0. exit");
    }
}
