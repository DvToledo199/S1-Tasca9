package level2.ejercicio5;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args){

        LocalDate date = LocalDate.of(1990,5,23);

        System.out.println("Is this date older than today? " + DateUtils.isBeforeToday(date));




    }
}
