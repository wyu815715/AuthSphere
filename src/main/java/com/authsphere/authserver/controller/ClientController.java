package com.authsphere.authserver.controller;


import com.authsphere.authserver.entity.Client;
import com.authsphere.authserver.service.ClientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService){
        this.clientService = clientService;
    }

    @PostMapping("/create")
    public String createClient(@RequestParam String clientId,
                               @RequestParam String rawSecret
                               ) {
        System.out .println("   .........create client .................");

        Client client = this.clientService.createClient(clientId,rawSecret);

        return client.getClientId();
    }
}
