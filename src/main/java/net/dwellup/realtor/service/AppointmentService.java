package net.dwellup.realtor.service;

import net.dwellup.realtor.dto.AppointmentDTO;

import java.util.List;

public interface AppointmentService {
    AppointmentDTO createAppointment(AppointmentDTO appointmentDTO);
    List<AppointmentDTO> getAllAppointments();
    AppointmentDTO getAppointmentById(Long appointmentId);
    AppointmentDTO updateAppointment(Long appointmentId, AppointmentDTO appointmentDTO);
    boolean deleteAppointment(Long appointmentId);
    List<AppointmentDTO> getAppointmentsByUserId(Long userId);
}
