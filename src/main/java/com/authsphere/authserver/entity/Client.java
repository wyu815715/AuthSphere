package com.authsphere.authserver.entity;

import com.authsphere.authserver.ClientStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "auth_client")
@Data
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String clientId;

    @Column(nullable = false)
    private String clientSecret;

    private String clientName;

    private String redirectUri; //

    @Enumerated(EnumType.STRING)
    private ClientStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
