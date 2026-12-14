package com.belgrano.spartacusgym.mappers;

import com.belgrano.spartacusgym.dto.PlanDTO;
import com.belgrano.spartacusgym.models.Plan;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PlanMapper {

    public PlanDTO toDTO(Plan plan) {
        if (plan == null) {
            return null;
        }
        PlanDTO dto = new PlanDTO();
        dto.setId(plan.getId());
        dto.setNombre(plan.getNombre());
        dto.setDuracionDias(plan.getDuracionDias());
        dto.setPrecio(plan.getPrecio());
        return dto;
    }

    public Plan toEntity(PlanDTO dto) {
        if (dto == null) {
            return null;
        }
        Plan plan = new Plan();
        plan.setId(dto.getId());
        plan.setNombre(dto.getNombre());
        plan.setDuracionDias(dto.getDuracionDias());
        plan.setPrecio(dto.getPrecio());
        return plan;
    }

    public List<PlanDTO> toDTOList(List<Plan> planes) {
        return planes.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}