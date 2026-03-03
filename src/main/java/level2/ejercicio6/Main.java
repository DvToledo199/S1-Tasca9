package level2.ejercicio6;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){

        Agenda agenda = new Agenda();

        Appointment dentistAppointment = new Appointment(
                "Dentist",
                LocalDateTime.now().minusDays(2)
        );

        Appointment gymAppointment = new Appointment(
                "Gym",
                LocalDateTime.now().plusHours(3)
        );

        Appointment studyAppointment = new Appointment(
                "Study Java",
                LocalDateTime.now().plusDays(1)
        );

        agenda.addAppointment(dentistAppointment);
        agenda.addAppointment(gymAppointment);
        agenda.addAppointment(studyAppointment);

        agenda.showUpcomingAppointments();




    }
}
