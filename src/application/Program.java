package application;

import modelEntities.Department;
import modelEntities.Seller;
import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {
        
        Department obj = new Department(1, "Books");
        Seller seller = new Seller(21, "Bob", "bob@gmail.com", LocalDate.of(2000,5,20), 3000.00, obj);
        System.out.println(seller);

    }
}
