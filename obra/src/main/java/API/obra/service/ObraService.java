package API.obra.service;

import API.obra.exception.BusinessException;
import API.obra.exception.ResourceNotFoundException;
import API.obra.model.Cliente;
import API.obra.model.Obra;
import API.obra.repository.ObraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ObraService {

    private final ObraRepository obraRepository;
    private final ClienteService clienteService;

    @Autowired
    public ObraService(ObraRepository obraRepository, ClienteService clienteService) {
        this.obraRepository = obraRepository;
        this.clienteService = clienteService;
    }

    @Transactional(readOnly = true)
    public List<Obra> listarTodos() {
        return obraRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Obra buscarPorId(Long id) {
        return obraRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Obra não encontrada com id: " + id));
    }

    @Transactional
    public Obra inserir(Obra obra) {
        if (obra == null) {
            throw new BusinessException("A obra não pode ser nula");
        }
        if (obra.getCliente() == null || obra.getCliente().getId() == null) {
            throw new BusinessException("O cliente não pode ser nulo");
        }
        // valida se o cliente existe
        Cliente cliente = clienteService.buscarPorId(obra.getCliente().getId());
        obra.setCliente(cliente);
        obra.setId(null);
        if (obra.getTotalGasto() == null) {
            obra.setTotalGasto(0.0);
        }
        return obraRepository.save(obra);
    }

    @Transactional
    public Obra atualizar(Long id, Obra obraAtualizada) {
        Obra obraExistente = buscarPorId(id);

        if (obraAtualizada.getCliente() == null || obraAtualizada.getCliente().getId() == null) {
            throw new BusinessException("O cliente não pode ser nulo");
        }
        Cliente cliente = clienteService.buscarPorId(obraAtualizada.getCliente().getId());

        obraExistente.setCliente(cliente);
        obraExistente.setDataInicio(obraAtualizada.getDataInicio());
        obraExistente.setDataFim(obraAtualizada.getDataFim());

        return obraRepository.save(obraExistente);
    }

    @Transactional
    public void apagar(Long id) {
        Obra obra = buscarPorId(id);
        obraRepository.delete(obra);
    }

    @Transactional
    public void recalcularTotalGasto(Obra obra) {
        double total = obra.getObraMateriais().stream()
                .mapToDouble(om -> om.getQuantidade() * om.getPreco())
                .sum();
        obra.setTotalGasto(total);
        obraRepository.save(obra);
    }
}
