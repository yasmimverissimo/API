package API.obra.service;

import API.obra.exception.BusinessException;
import API.obra.exception.ResourceNotFoundException;
import API.obra.model.Material;
import API.obra.model.Obra;
import API.obra.model.ObraMaterial;
import API.obra.repository.ObraMaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ObraMaterialService {

    private final ObraMaterialRepository obraMaterialRepository;
    private final ObraService obraService;
    private final MaterialService materialService;

    @Autowired
    public ObraMaterialService(ObraMaterialRepository obraMaterialRepository,
                                ObraService obraService,
                                MaterialService materialService) {
        this.obraMaterialRepository = obraMaterialRepository;
        this.obraService = obraService;
        this.materialService = materialService;
    }

    @Transactional(readOnly = true)
    public List<ObraMaterial> listarTodos() {
        return obraMaterialRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<ObraMaterial> listarPorObra(Long obraId) {
        return obraMaterialRepository.findByObraId(obraId);
    }

    @Transactional(readOnly = true)
    public ObraMaterial buscarPorId(Long id) {
        return obraMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro de material da obra não encontrado com id: " + id));
    }

    @Transactional
    public ObraMaterial inserir(Long obraId, Long materialId, ObraMaterial dados) {
        if (dados == null) {
            throw new BusinessException("Os dados de material gasto não podem ser nulos");
        }
        if (dados.getQuantidade() == null || dados.getQuantidade() <= 0) {
            throw new BusinessException("A quantidade deve ser maior que zero");
        }
        if (dados.getPreco() == null || dados.getPreco() <= 0) {
            throw new BusinessException("O preço deve ser maior que zero");
        }

        Obra obra = obraService.buscarPorId(obraId);
        Material material = materialService.buscarPorId(materialId);

        ObraMaterial obraMaterial = new ObraMaterial();
        obraMaterial.setObra(obra);
        obraMaterial.setMaterial(material);
        obraMaterial.setQuantidade(dados.getQuantidade());
        obraMaterial.setPreco(dados.getPreco());

        ObraMaterial salvo = obraMaterialRepository.save(obraMaterial);

        obra.getObraMateriais().add(salvo);
        obraService.recalcularTotalGasto(obra);

        return salvo;
    }

    @Transactional
    public ObraMaterial atualizar(Long id, ObraMaterial dadosAtualizados) {
        ObraMaterial existente = buscarPorId(id);

        if (dadosAtualizados.getQuantidade() == null || dadosAtualizados.getQuantidade() <= 0) {
            throw new BusinessException("A quantidade deve ser maior que zero");
        }
        if (dadosAtualizados.getPreco() == null || dadosAtualizados.getPreco() <= 0) {
            throw new BusinessException("O preço deve ser maior que zero");
        }

        existente.setQuantidade(dadosAtualizados.getQuantidade());
        existente.setPreco(dadosAtualizados.getPreco());

        ObraMaterial salvo = obraMaterialRepository.save(existente);
        obraService.recalcularTotalGasto(salvo.getObra());

        return salvo;
    }

    @Transactional
    public void apagar(Long id) {
        ObraMaterial obraMaterial = buscarPorId(id);
        Obra obra = obraMaterial.getObra();
        obraMaterialRepository.delete(obraMaterial);
        obra.getObraMateriais().removeIf(om -> om.getId().equals(id));
        obraService.recalcularTotalGasto(obra);
    }
}

