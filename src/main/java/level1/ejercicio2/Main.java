package level1.ejercicio2;

public class Main {
    public static void main(String[] args){

        Task lowPriorityTask = new Task("Clean desk", Task.Level.LOW);
        Task mediumPriorityTask = new Task("Study Java", Task.Level.MEDIUM);
        Task highPriority = new Task("Submit project", Task.Level.HIGH);

        lowPriorityTask.printTaskInfo();

        mediumPriorityTask.printTaskInfo();

        highPriority.printTaskInfo();


    }


}
