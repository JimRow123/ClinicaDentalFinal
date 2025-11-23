package com.clinicadental.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clinicadental.entities.Cita;
import com.clinicadental.entities.Dentista;
import com.clinicadental.entities.Paciente;
import com.clinicadental.repositories.CitaRepository;
import com.clinicadental.repositories.DentistaRepository;
import com.clinicadental.repositories.PacienteRepository;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private DentistaRepository dentistaRepository;

    public Cita agendarCita(Long pacienteId, Long dentistaId, LocalDateTime fechaHora, String tratamiento, String observacion) throws Exception {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new Exception("Paciente no encontrado"));

        Dentista dentista = dentistaRepository.findById(dentistaId)
                .orElseThrow(() -> new Exception("Dentista no encontrado"));

        Optional<Cita> citaExistente = citaRepository.findByDentistaAndFechaHora(dentista, fechaHora);
        if (citaExistente.isPresent()) {
            throw new Exception("El dentista ya tiene una cita a esa hora");
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setDentista(dentista);
        cita.setFechaHora(fechaHora);
        cita.setTratamiento(tratamiento);
        cita.setObservacion(observacion);

        return citaRepository.save(cita);
    }

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }
}
