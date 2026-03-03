package level2.ejercicio3;


import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();

        System.out.println("Current date: " + date);

        LocalDate modifiedDate = date.plusDays(35);

        System.out.println("Modified date: " + modifiedDate);


    }
}
