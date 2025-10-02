package it.start2impact;

import it.start2impact.exception.EmptyException;
import it.start2impact.model.User;
import it.start2impact.services.ReadFileCsv;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            List<User> userList = ReadFileCsv.readUserCsv();
            System.out.println(userList);

        }catch (IOException e){
            System.out.println("Impossible read the file");
        } catch (ParseException | IllegalArgumentException e) {
            System.out.println("Check your data");
        } catch (Exception e){
            System.out.println(e.getMessage());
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
