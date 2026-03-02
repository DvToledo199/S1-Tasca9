package level1.ejercicio3;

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

    private String name;
    private Level level;

    public Task(String name, Level level) {

        this.name = name;
        this.level = level;
    }


    }
