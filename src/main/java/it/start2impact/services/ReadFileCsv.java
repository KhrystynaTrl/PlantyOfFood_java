package it.start2impact.services;

import it.start2impact.exception.EmptyException;
import it.start2impact.model.Product;
import it.start2impact.model.Sale;
import it.start2impact.model.User;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public abstract class ReadFileCsv {
    private static final String PATH_USERS_CSV = "src/main/resources/csv/utenti.csv";
    private static final String PATH_PRODUCTS_CSV = "src/main/resources/csv/prodotti.csv";
    private static final String PATH_SALES_CSV = "src/main/resources/csv/vendite.csv";

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALY);
    //        Path salesPath = Paths.get(PATH_SALES_CSV);

    public static List<User> readUserCsv() throws IOException, EmptyException, ParseException {
        List<User> userList = new ArrayList<>();
        Path usersPath = Paths.get(PATH_USERS_CSV);
        List<String> rows = getLinesAndRemoveFirst(usersPath);
        for(String row: rows){
            String[] elem = row.split(";");
            if(elem.length >= 6){
                User user = new User();
                user.setId(Integer.parseInt(parseElem(elem[0])));
                user.setName(parseElem(elem[1]));
                user.setSurname(parseElem(elem[2]));
                user.setDateOfBirth(sdf.parse(parseElem(elem[3])));
                user.setAddress(parseElem(elem[4]));
                user.setDocument(parseElem(elem[5]));
                userList.add(user);
            }
        }
        return userList;
    }

    public static List<Product> readProductsCsv() throws IOException, EmptyException, ParseException{
        List<Product> productList = new ArrayList<>();
        Path productsPath = Paths.get(PATH_PRODUCTS_CSV);
        List<String> rows = getLinesAndRemoveFirst(productsPath);
        for (String row :rows){
            String[] elem = row.split(";");
            if(elem.length >= 6){
                Product product = new Product();
                product.setId(Integer.parseInt(parseElem(elem[0])));
                product.setName(parseElem(elem[1]));
                product.setEntryDate(sdf.parse(parseElem(elem[2])));
                product.setPrice(parseElem(elem[3]));
                product.setBrand(parseElem(elem[4]));
                product.setAvailable(parseElem(elem[5]).equalsIgnoreCase("SI"));
                productList.add(product);
            }
        }
        return productList;

    }

    public static List<Sale> readSalesCsv() throws IOException, EmptyException, NullPointerException {
        List<Sale> saleList = new ArrayList<>();
        Path salePath = Paths.get(PATH_SALES_CSV);
        List<String> rows = getLinesAndRemoveFirst(salePath);
        for(String row : rows){
            String[] elem = row.split(";");
            if(elem.length >= 3){
                Sale sale = new Sale();
                sale.setId(Integer.parseInt(parseElem(elem[0])));
                sale.setProductId(Integer.parseInt(parseElem(elem[1])));
                sale.setUserId(Integer.parseInt(parseElem(elem[2])));
                saleList.add(sale);
            }
        }
        return saleList;

    }

    private static List<String> getLinesAndRemoveFirst(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        lines.removeFirst();
        return lines;
    }

    private static String parseElem(String striga) throws EmptyException{
        if(StringUtils.isNotBlank(striga)){
            return striga.trim();
        }
        throw new EmptyException("empty field error");
    }
}
