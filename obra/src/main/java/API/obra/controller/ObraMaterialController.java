package API.obra.controller;

import API.obra.model.ObraMaterial;
import API.obra.service.ObraMaterialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/obras/{obraId}/materiais/{materialId}/gastos")
public class ObraMaterialController {

    private final ObraMaterialService obraMaterialService;

    @Autowired
    public ObraMaterialController(ObraMaterialService obraMaterialService) {
        this.obraMaterialService = obraMaterialService;
    }

    @PostMapping
    public ResponseEntity<ObraMaterial> inserir(
        @PathVariable Long obraId,
        @PathVariable Long materialId,
        @Valid @RequestBody ObraMaterial dados) {
        ObraMaterial salvo = obraMaterialService.inserir(obraId, materialId, dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }
}
