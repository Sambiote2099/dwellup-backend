package net.dwellup.realtor.mapper;

import net.dwellup.realtor.dto.AppointmentDTO;
import net.dwellup.realtor.entity.Appointment;

public class AppointmentMapper {

    public static AppointmentDTO toDto(Appointment appointment) {
        if (appointment == null) {
            return null;
        }
        return AppointmentDTO.builder()
                .appointmentId(appointment.getAppointmentId())
                .userId(appointment.getUserId())
                .propertyId(appointment.getPropertyId())
                .appointmentDate(appointment.getAppointmentDate())
                .agentId(appointment.getAgentId())
                .build();
    }

    public static Appointment toEntity(AppointmentDTO appointmentDTO) {
        if (appointmentDTO == null) {
            return null;
        }
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(appointmentDTO.getAppointmentId());
        appointment.setUserId(appointmentDTO.getUserId());
        appointment.setPropertyId(appointmentDTO.getPropertyId());
        appointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        appointment.setAgentId(appointmentDTO.getAgentId());
        return appointment;
    }
}
