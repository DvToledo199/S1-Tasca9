package level1.ejercicio3;

public class Main {
    public static void main(String[] args){

        Task lowPriorityTask = new Task("Clean desk", Task.Level.LOW);
        Task mediumPriorityTask = new Task("Study Java", Task.Level.MEDIUM);
        Task highPriority = new Task("Submit project", Task.Level.HIGH);

        System.out.println(Task.Level.LOW.getColor());
        System.out.println(Task.Level.MEDIUM.getColor());
        System.out.println(Task.Level.HIGH.getColor());



    }


}
