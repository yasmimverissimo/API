package API.obra.service;

import API.obra.exception.BusinessException;
import  API.obra.exception.ResourceNotFoundException;
import  API.obra.model.Cliente;
import  API.obra.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com id: " + id));
    }

    @Transactional
    public Cliente inserir(Cliente cliente) {
        if (cliente == null) {
            throw new BusinessException("O cliente não pode ser nulo");
        }
        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new BusinessException("O nome do cliente não pode ser nulo ou vazio");
        }
        cliente.setId(null);
        return clienteRepository.save(cliente);
    }

    @Transactional
    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente clienteExistente = buscarPorId(id);

        if (clienteAtualizado.getNome() == null || clienteAtualizado.getNome().isBlank()) {
            throw new BusinessException("O nome do cliente não pode ser nulo ou vazio");
        }

        clienteExistente.setNome(clienteAtualizado.getNome());
        return clienteRepository.save(clienteExistente);
    }

    @Transactional
    public void apagar(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }
}

