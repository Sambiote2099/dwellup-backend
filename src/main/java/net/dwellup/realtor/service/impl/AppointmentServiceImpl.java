package net.dwellup.realtor.service.impl;

import net.dwellup.realtor.dto.AppointmentDTO;
import net.dwellup.realtor.entity.Appointment;
import net.dwellup.realtor.mapper.AppointmentMapper;
import net.dwellup.realtor.repository.AppointmentRepository;
import net.dwellup.realtor.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public AppointmentServiceImpl(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public AppointmentDTO createAppointment(AppointmentDTO appointmentDTO) {
        Appointment appointment = AppointmentMapper.toEntity(appointmentDTO);
        Appointment savedAppointment = appointmentRepository.save(appointment);
        return AppointmentMapper.toDto(savedAppointment);
    }

    @Override
    public List<AppointmentDTO> getAllAppointments() {
        List<Appointment> appointments = appointmentRepository.findAll();
        return appointments.stream()
                .map(AppointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentDTO getAppointmentById(Long appointmentId) {
        Optional<Appointment> appointment = appointmentRepository.findById(appointmentId);
        return appointment.map(AppointmentMapper::toDto).orElse(null);
    }

    @Override
    public AppointmentDTO updateAppointment(Long appointmentId, AppointmentDTO appointmentDTO) {
        if (!appointmentRepository.existsById(appointmentId)) {
            return null;
        }
        Appointment appointment = AppointmentMapper.toEntity(appointmentDTO);
        appointment.setAppointmentId(appointmentId);
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return AppointmentMapper.toDto(updatedAppointment);
    }

    @Override
    public boolean deleteAppointment(Long appointmentId) {
        if (appointmentRepository.existsById(appointmentId)) {
            appointmentRepository.deleteById(appointmentId);
            return true;
        }
        return false;
    }

    @Override
    public List<AppointmentDTO> getAppointmentsByUserId(Long userId) {
        List<Appointment> appointments = appointmentRepository.findByUserIdOrAgentId(userId, userId);
        return appointments.stream()
                .map(AppointmentMapper::toDto)
                .toList();
    }
}
