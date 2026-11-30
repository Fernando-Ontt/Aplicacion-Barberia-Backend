package com.sistemabarberia.fadex_backend.modules.ruleta.engine.controller;


import com.sistemabarberia.fadex_backend.commons.response.ApiResponse;
import com.sistemabarberia.fadex_backend.modules.ruleta.engine.service.IRuletaEngineService;
import com.sistemabarberia.fadex_backend.modules.ruleta.recompensa.dto.response.RecompensaObtenidaResponseDTO;
import com.sistemabarberia.fadex_backend.modules.ruleta.ruleta.dto.response.RuletaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ruleta")
@RequiredArgsConstructor
public class RuletaEngineController {

    private final IRuletaEngineService ruletaEngineService;

    @GetMapping("/mi-ruleta")
    @PreAuthorize("hasAuthority('FIDELIZACION_READ')")
    public ResponseEntity<ApiResponse<RuletaResponseDTO>> obtenerMiRuleta() {
        return ResponseEntity.ok(ApiResponse.ok("Ruleta obtenida correctamente.", ruletaEngineService.obtenerMiRuletaDisponible()));
    }

    @PostMapping("/girar")
    @PreAuthorize("hasAuthority('FIDELIZACION_READ')")
    public ResponseEntity<ApiResponse<RecompensaObtenidaResponseDTO>> girar() {
        return ResponseEntity.ok(ApiResponse.ok("Giro realizado correctamente.", ruletaEngineService.girarConTarjetaDisponible()));
    }

    @GetMapping("/mi-ruleta/{tarjetaId}")
    public ResponseEntity<ApiResponse<RuletaResponseDTO>> obtenerMiRuleta(@PathVariable Long tarjetaId) {
        return ResponseEntity.ok(ApiResponse.ok("Ruleta obtenida correctamente.", ruletaEngineService.obtenerMiRuletaPorTarjetaId(tarjetaId)));
    }

    @PostMapping("/girar/{tarjetaId}")
    @PreAuthorize("hasAuthority('FIDELIZACION_READ')")
    public ResponseEntity<ApiResponse<RecompensaObtenidaResponseDTO>> girar(@PathVariable Long tarjetaId) {
        return ResponseEntity.ok(ApiResponse.ok("Giro realizado correctamente.", ruletaEngineService.girarPorTarjetaId(tarjetaId)));
    }
}
