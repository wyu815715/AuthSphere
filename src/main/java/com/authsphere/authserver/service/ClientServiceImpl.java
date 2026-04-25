package com.authsphere.authserver.service;

import com.authsphere.authserver.ClientStatus;
import com.authsphere.authserver.entity.Client;
import com.authsphere.authserver.repository.ClientRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public ClientServiceImpl(ClientRepository clientRepository
                             ) {
        this.clientRepository = clientRepository;

    }

    @Override
    public Client validate(String clientId, String clientSecret) {

        Client client = clientRepository.findByClientId(clientId).orElseThrow();;

        if (client.getStatus() == ClientStatus.DISABLED) {
            throw new RuntimeException("Client disabled");
        }

        if (!passwordEncoder.matches(clientSecret, client.getClientSecret())) {
            throw new RuntimeException("Invalid client secret");
        }

        return client;
    }

    @Override
    public Client createClient(String clientId, String rawSecret) {

        Client client = new Client();
        client.setClientId(clientId);
        client.setClientSecret(passwordEncoder.encode(rawSecret));
        client.setStatus(ClientStatus.ACTIVE);

        return clientRepository.save(client);
    }
}