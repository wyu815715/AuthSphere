package com.authsphere.authserver.repository;

import com.authsphere.authserver.entity.Client;
import com.authsphere.authserver.entity.Permission;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery;

import java.util.Optional;
import java.util.function.Function;

public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByClientName(String name);

   Optional<Client> findByClientId(String clientId);
}
