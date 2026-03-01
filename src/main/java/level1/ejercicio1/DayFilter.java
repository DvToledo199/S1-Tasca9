package level1.ejercicio1;

public class DayFilter {

    enum Day {
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
    }

    public static void filter(Day day) {

        switch (day) {
            case Saturday:
            case Sunday:
                System.out.println("It's a holiday");
                break;

            default:
                System.out.println("It's a workday");
                break;
        }

    }
}
