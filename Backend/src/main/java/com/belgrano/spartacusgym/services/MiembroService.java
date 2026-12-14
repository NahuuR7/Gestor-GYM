package com.belgrano.spartacusgym.services;

import com.belgrano.spartacusgym.dto.MiembroDTO;
import com.belgrano.spartacusgym.mappers.MiembroMapper;
import com.belgrano.spartacusgym.models.Miembro;
import com.belgrano.spartacusgym.models.Plan;
import com.belgrano.spartacusgym.repositories.MiembroRepository;
import com.belgrano.spartacusgym.repositories.PlanRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class MiembroService {

    private final MiembroRepository miembroRepository;
    private final PlanRepository planRepository;
    private final MiembroMapper miembroMapper;

    public MiembroService(MiembroRepository miembroRepository,
                          PlanRepository planRepository,
                          MiembroMapper miembroMapper) {
        this.miembroRepository = miembroRepository;
        this.planRepository = planRepository;
        this.miembroMapper = miembroMapper;
    }

    public Page<MiembroDTO> obtenerPaginados(String turno, String busqueda, Pageable pageable) {
        Page<Miembro> miembros;

        if (!turno.isEmpty() && !busqueda.isEmpty()) {
            miembros = miembroRepository.buscarPorTurnoYTextoExtenso(turno, busqueda, pageable);
        } else if (!turno.isEmpty()) {
            miembros = miembroRepository.findByTurno(turno, pageable);
        } else if (!busqueda.isEmpty()) {
            miembros = miembroRepository.findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCaseOrDniContainingIgnoreCase(
                    busqueda, busqueda, busqueda, pageable);
        } else {
            miembros = miembroRepository.findAll(pageable);
        }

        return miembros.map(miembroMapper::toDTO);
    }

    public long contarTotal() {
        return miembroRepository.count();
    }

    public long contarPorTurno(String turno) {
        return miembroRepository.countByTurno(turno);
    }

    public long contarActivos() {
        return miembroRepository.countByFechaVencimientoGreaterThanEqual(LocalDate.now());
    }

    public MiembroDTO guardarMiembro(MiembroDTO miembroDTO) {
        Miembro miembro = miembroMapper.toEntity(miembroDTO);

        if (miembroDTO.getPlan() != null && miembroDTO.getPlan().getId() != null) {
            Plan planReal = planRepository.findById(miembroDTO.getPlan().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Plan no encontrado con id: " + miembroDTO.getPlan().getId()));
            miembro.setPlan(planReal);
            miembro.setFechaVencimiento(LocalDate.now().plusDays(planReal.getDuracionDias()));
        } else {
            miembro.setPlan(null);
            miembro.setFechaVencimiento(null);
        }

        Miembro guardado = miembroRepository.save(miembro);
        return miembroMapper.toDTO(guardado);
    }

    public MiembroDTO actualizarMiembro(Long id, MiembroDTO miembroDTO) {
        if (!miembroRepository.existsById(id)) {
            throw new EntityNotFoundException("Miembro no encontrado con id: " + id);
        }
        miembroDTO.setId(id);
        return guardarMiembro(miembroDTO);
    }

    public void eliminarMiembro(Long id) {
        if (!miembroRepository.existsById(id)) {
            throw new EntityNotFoundException("Miembro no encontrado con id: " + id);
        }
        miembroRepository.deleteById(id);
    }
}