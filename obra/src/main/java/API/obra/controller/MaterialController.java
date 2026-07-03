package API.obra.controller;

import API.obra.model.Material;
import API.obra.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materiais")
public class MaterialController {

    private final MaterialService materialService;

    @Autowired
    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public ResponseEntity<List<Material>> listarTodos() {
        return ResponseEntity.ok(materialService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Material> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(materialService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Material> inserir(@Valid @RequestBody Material material) {
        Material salvo = materialService.inserir(material);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Material> atualizar(@PathVariable Long id, @Valid @RequestBody Material material) {
        return ResponseEntity.ok(materialService.atualizar(id, material));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> Apagar(@PathVariable Long id) {
        materialService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
