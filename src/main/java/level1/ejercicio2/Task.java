package level1.ejercicio2;

public class Task {

    enum Level {
        LOW, MEDIUM, HIGH
    }

    private String name;
    private Level level;

    public Task(String name, Level level) {

        this.name = name;
        this.level = level;
    }

    public void printTaskInfo(){
        switch (level){
            case LOW:
                System.out.println("This task has low priority.");
                break;
            case MEDIUM:
                System.out.println("This task has medium priority.");
                break;
            case HIGH:
                System.out.println("This task has high priority.");
                break;
        }
    }
}
