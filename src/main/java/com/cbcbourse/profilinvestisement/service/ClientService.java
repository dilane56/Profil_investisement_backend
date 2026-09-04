package com.cbcbourse.profilinvestisement.service;

import com.cbcbourse.profilinvestisement.dto.client.ClientRequest;
import com.cbcbourse.profilinvestisement.dto.client.ClientResponse;
import com.cbcbourse.profilinvestisement.exception.ResourceNotFoundException;
import com.cbcbourse.profilinvestisement.mapper.ClientMapper;
import com.cbcbourse.profilinvestisement.model.Client;
import com.cbcbourse.profilinvestisement.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    public ClientResponse findById(Long id) {
        return clientMapper.toResponse(getClientOrThrow(id));
    }

    @Transactional
    public ClientResponse create(ClientRequest request) {
        if (clientRepository.existsByEmail(request.getEmail()))
            throw new IllegalArgumentException("Un client avec l'email " + request.getEmail() + " existe déjà");
        return clientMapper.toResponse(clientRepository.save(clientMapper.toEntity(request)));
    }

    @Transactional
    public ClientResponse update(Long id, ClientRequest request) {
        Client client = getClientOrThrow(id);
        clientMapper.updateEntity(request, client);
        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Transactional
    public void delete(Long id) {
        if (!clientRepository.existsById(id))
            throw new ResourceNotFoundException("Client introuvable avec l'id : " + id);
        clientRepository.deleteById(id);
    }

    public Client getClientOrThrow(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id : " + id));
    }
}
