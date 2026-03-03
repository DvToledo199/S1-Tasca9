package level2.ajercicio1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args){

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateAndTime = LocalDateTime.now();

        System.out.println(date);
        System.out.println(time);
        System.out.println(dateAndTime);
    }
}
