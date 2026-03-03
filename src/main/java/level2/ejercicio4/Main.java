package level2.ejercicio4;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args){

        LocalDateTime date = LocalDateTime.now();

        System.out.println("Current date: " + date);

        DateTimeFormatter formatDate1 = DateTimeFormatter.ofPattern ("dd-MM-yyyy HH:mm:ss");
        String date1 = date.format(formatDate1);

        System.out.println("First format: " +date1);

        DateTimeFormatter formatDate2 = DateTimeFormatter.ofPattern ("MM-dd-yyyy ss:mm:HH");
        String date2 = date.format(formatDate2);

        System.out.println("Second format: " + date2);

    }
}
