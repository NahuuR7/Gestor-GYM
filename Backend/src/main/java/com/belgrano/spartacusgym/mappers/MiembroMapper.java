package com.belgrano.spartacusgym.mappers;

import com.belgrano.spartacusgym.dto.MiembroDTO;
import com.belgrano.spartacusgym.models.Miembro;
import org.springframework.stereotype.Component;

@Component
public class MiembroMapper {

    private final PlanMapper planMapper;

    public MiembroMapper(PlanMapper planMapper) {
        this.planMapper = planMapper;
    }

    public MiembroDTO toDTO(Miembro miembro) {
        if (miembro == null) {
            return null;
        }
        MiembroDTO dto = new MiembroDTO();
        dto.setId(miembro.getId());
        dto.setDni(miembro.getDni());
        dto.setNombre(miembro.getNombre());
        dto.setApellido(miembro.getApellido());
        dto.setEdad(miembro.getEdad());
        dto.setTurno(miembro.getTurno());
        dto.setPlan(planMapper.toDTO(miembro.getPlan()));
        dto.setMetodoPago(miembro.getMetodoPago());
        dto.setFechaVencimiento(miembro.getFechaVencimiento());
        return dto;
    }

    public Miembro toEntity(MiembroDTO dto) {
        if (dto == null) {
            return null;
        }
        Miembro miembro = new Miembro();
        miembro.setId(dto.getId());
        miembro.setDni(dto.getDni());
        miembro.setNombre(dto.getNombre());
        miembro.setApellido(dto.getApellido());
        miembro.setEdad(dto.getEdad());
        miembro.setTurno(dto.getTurno());
        miembro.setPlan(planMapper.toEntity(dto.getPlan()));
        miembro.setMetodoPago(dto.getMetodoPago());
        miembro.setFechaVencimiento(dto.getFechaVencimiento());
        return miembro;
    }
}