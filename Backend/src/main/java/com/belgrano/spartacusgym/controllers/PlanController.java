package com.belgrano.spartacusgym.controllers;

import com.belgrano.spartacusgym.dto.PlanDTO;
import com.belgrano.spartacusgym.services.PlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planes")
@CrossOrigin(origins = "*")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public ResponseEntity<List<PlanDTO>> obtenerPlanes() {
        return ResponseEntity.ok(planService.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<PlanDTO> crearPlan(@Valid @RequestBody PlanDTO planDTO) {
        return new ResponseEntity<>(planService.guardarPlan(planDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanDTO> actualizarPlan(@PathVariable("id") Long id, @Valid @RequestBody PlanDTO planDTO) {
        return ResponseEntity.ok(planService.actualizarPlan(id, planDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlan(@PathVariable("id") Long id) {
        planService.eliminarPlan(id);
        return ResponseEntity.noContent().build();
    }
}