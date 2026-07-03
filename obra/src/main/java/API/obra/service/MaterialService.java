package API.obra.service;

import API.obra.exception.BusinessException;
import API.obra.exception.ResourceNotFoundException;
import API.obra.model.Material;
import API.obra.repository.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    @Autowired
    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Transactional(readOnly = true)
    public List<Material> listarTodos() {
        return materialRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Material buscarPorId(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Material não encontrado com id: " + id));
    }

    @Transactional
    public Material inserir(Material material) {
        if (material == null) {
            throw new BusinessException("O material não pode ser nulo");
        }
        if (material.getDescricao() == null || material.getDescricao().isBlank()) {
            throw new BusinessException("A descrição do material não pode ser nula ou vazia");
        }
        material.setId(null);
        return materialRepository.save(material);
    }

    @Transactional
    public Material atualizar(Long id, Material materialAtualizado) {
        Material materialExistente = buscarPorId(id);

        if (materialAtualizado.getDescricao() == null || materialAtualizado.getDescricao().isBlank()) {
            throw new BusinessException("A descrição do material não pode ser nula ou vazia");
        }

        materialExistente.setDescricao(materialAtualizado.getDescricao());
        return materialRepository.save(materialExistente);
    }

    @Transactional
    public void apagar(Long id) {
        Material material = buscarPorId(id);
        materialRepository.delete(material);
    }
}
