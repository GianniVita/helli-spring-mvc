package org.lessons.java.spring.hello_spring_mvc.controller;

import java.util.ArrayList;
import java.util.List;
import org.lessons.java.spring.hello_spring_mvc.model.Appointment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppointmentController {

    // Lista statica per memorizzare gli appuntamenti (per semplicità)
    private static List<Appointment> appointments = new ArrayList<>();

    // Inizializzazione con appuntamenti di esempio
    static {
        appointments.add(new Appointment("Riunione Team", "Discussione progetto Spring", "2026-05-15"));
        appointments.add(new Appointment("Visita medica", "Controllo di routine", "2026-04-30"));
        appointments.add(new Appointment("Pranzo con cliente", "Presentazione nuove feature", "2026-05-10"));
    }

    // Rotta HOME
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Rotta LISTA APPUNTAMENTI
    @GetMapping("/appointments")
    public String listAppointments(Model model) {
        model.addAttribute("appointments", appointments);
        model.addAttribute("totalAppointments", appointments.size());
        return "appointments";
    }

    // Rotta FORM PER NUOVO APPUNTAMENTO
    @GetMapping("/appointments/new")
    public String newAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "new-appointment";
    }

    // Rotta POST PER AGGIUNGERE APPUNTAMENTO
    @PostMapping("/appointments/add")
    public String addAppointment(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String date) {

        Appointment app = new Appointment(title, description, date);
        appointments.add(app);
        return "redirect:/appointments";
    }

    // Rotta DETTAGLIO APPUNTAMENTO
    @GetMapping("/appointments/detail/{id}")
    public String appointmentDetail(@PathVariable int id, Model model) {
        Appointment appointment = appointments.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);

        if (appointment == null) {
            return "redirect:/appointments";
        }

        model.addAttribute("appointment", appointment);
        return "detail";
    }
}
