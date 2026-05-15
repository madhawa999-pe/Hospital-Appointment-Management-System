package com.example.Appointment.Controller;

import com.example.Appointment.Model.Appointment;
import com.example.Appointment.Service.AppointmentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment a) {
        return service.createAppointment(a);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }

    @GetMapping("/{id}")
    public Appointment getById(@PathVariable int id) {
        return service.getAppointmentById(id);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody Appointment a) {
        return service.updateAppointment(id, a);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteAppointment(id);
    }
}