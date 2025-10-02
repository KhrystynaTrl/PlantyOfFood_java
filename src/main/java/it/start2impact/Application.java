package it.start2impact;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Application {
    public static final String PATH_USERS_CSV = "src/main/resources/csv/utenti.csv";
    public static final String PATH_PRODUCTS_CSV = "src/main/resources/csv/prodotti.csv";
    public static final String PATH_SALES_CSV = "src/main/resources/csv/vendite.csv";

    public static void main(String[] args) {
        Path usersPath = Paths.get(PATH_USERS_CSV);
        Path productsPath = Paths.get(PATH_PRODUCTS_CSV);
        Path salesPath = Paths.get(PATH_SALES_CSV);

    }


    private static void printMenu() {
        System.out.println("1. View all products");
        System.out.println("2. Buy a product");
        System.out.println("3. Return a product");
        System.out.println("4. Add new product");
        System.out.println("0. exit");
    }

}
