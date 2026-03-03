package level2.ejercicio6;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Agenda {

    private ArrayList<Appointment> appointments;

    public Agenda() {
        this.appointments = new ArrayList<>();
    }

    public void addAppointment(Appointment appointment){
        appointments.add(appointment);
    }

    public void showUpcomingAppointments(){
        LocalDateTime now = LocalDateTime.now();

        for (Appointment appointment : appointments){

            if (appointment.getDateTime().isAfter(now)){
                System.out.println(
                        appointment.getTitle() + " - " + appointment.getDateTime()
                );
            }
        }

    }
}
