package API.obra.controller;

import API.obra.model.ObraMaterial;
import API.obra.service.ObraMaterialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gastos")
public class GastoMaterialController {

    private final ObraMaterialService obraMaterialService;

    @Autowired
    public GastoMaterialController(ObraMaterialService obraMaterialService) {
        this.obraMaterialService = obraMaterialService;
    }

    @GetMapping
    public ResponseEntity<List<ObraMaterial>> listarTodos() {
        return ResponseEntity.ok(obraMaterialService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ObraMaterial> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(obraMaterialService.buscarPorId(id));
    }

    @GetMapping("/obra/{obraId}")
    public ResponseEntity<List<ObraMaterial>> listarPorObra(@PathVariable Long obraId) {
        return ResponseEntity.ok(obraMaterialService.listarPorObra(obraId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ObraMaterial> atualizar(@PathVariable Long id, @Valid @RequestBody ObraMaterial dados) {
        return ResponseEntity.ok(obraMaterialService.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        obraMaterialService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
