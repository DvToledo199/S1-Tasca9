package level1.ejercicio4;

public class Task {

    enum Level {
        LOW ("green"), MEDIUM("yellow"), HIGH("red");

        private String color;

        private Level (String color){
            this.color = color;
        }

        public String getColor(){
            return color;
        }
    }


    public static void testLevel(String input) {
        try {
            Level parsedLevel = Level.valueOf(input);
            System.out.println("Converted level: " + parsedLevel);
            System.out.println("Color: " + parsedLevel.getColor());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid level value: " + input);
        }
    }
    }
