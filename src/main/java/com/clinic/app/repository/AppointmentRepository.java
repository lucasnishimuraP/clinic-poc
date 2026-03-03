package com.clinic.app.repository;

import com.clinic.app.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByClientCpf(String cpf);
    Optional<Appointment> findByDateTime(LocalDateTime dateTime);
}
