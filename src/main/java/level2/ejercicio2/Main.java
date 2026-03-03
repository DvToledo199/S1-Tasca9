package level2.ejercicio2;

import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args){

        LocalDate dateNow = LocalDate.now();

        LocalDate dateAll = LocalDate.of(1990,05,23);

        Period difference = Period.between(dateAll,dateNow);

        System.out.println(difference);
    }
}
