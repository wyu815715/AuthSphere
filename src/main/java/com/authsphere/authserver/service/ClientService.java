package com.authsphere.authserver.service;

import com.authsphere.authserver.entity.Client;

public interface ClientService {
    Client validate(String clientId, String clientSecret);
    Client createClient(String clientId, String rawSecret);
}
