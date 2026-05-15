package com.example.Appointment.Service;

import com.example.Appointment.Model.Appointment;
import com.example.Appointment.Repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    // CREATE
    public Appointment createAppointment(Appointment a) {
        return repo.save(a);
    }

    // GET ALL
    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    // GET BY ID
    public Appointment getAppointmentById(int id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public String updateAppointment(int id, Appointment updated) {
        return repo.findById(id).map(a -> {

            a.setPatientName(updated.getPatientName());
            a.setDoctorName(updated.getDoctorName());
            a.setDate(updated.getDate());
            a.setTime(updated.getTime());
            a.setStatus(updated.getStatus());

            repo.save(a);

            return "Updated Successfully";

        }).orElse("Not Found");
    }

    // DELETE
    public String deleteAppointment(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Deleted Successfully";
        }
        return "Not Found";
    }
}