package com.belgrano.spartacusgym.services;

import com.belgrano.spartacusgym.dto.PlanDTO;
import com.belgrano.spartacusgym.mappers.PlanMapper;
import com.belgrano.spartacusgym.models.Plan;
import com.belgrano.spartacusgym.repositories.PlanRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    private final PlanRepository planRepository;
    private final PlanMapper planMapper;

    public PlanService(PlanRepository planRepository, PlanMapper planMapper) {
        this.planRepository = planRepository;
        this.planMapper = planMapper;
    }

    public List<PlanDTO> obtenerTodos() {
        return planMapper.toDTOList(planRepository.findAll());
    }

    public PlanDTO guardarPlan(PlanDTO planDTO) {
        Plan plan = planMapper.toEntity(planDTO);
        Plan guardado = planRepository.save(plan);
        return planMapper.toDTO(guardado);
    }

    public PlanDTO actualizarPlan(Long id, PlanDTO planDTO) {
        Plan planExistente = planRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Plan no encontrado con id: " + id));

        planExistente.setNombre(planDTO.getNombre());
        planExistente.setDuracionDias(planDTO.getDuracionDias());
        planExistente.setPrecio(planDTO.getPrecio());

        Plan actualizado = planRepository.save(planExistente);
        return planMapper.toDTO(actualizado);
    }

    public void eliminarPlan(Long id) {
        if (!planRepository.existsById(id)) {
            throw new EntityNotFoundException("Plan no encontrado con id: " + id);
        }
        planRepository.deleteById(id);
    }
}