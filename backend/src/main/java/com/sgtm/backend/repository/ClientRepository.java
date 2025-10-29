package com.sgtm.backend.repository;

import org.springframework.stereotype.Repository;
import com.sgtm.backend.model.Client;
import org.springframework.data.repository.CrudRepository;

@Repository
public interface ClientRepository extends CrudRepository<Client, Long> {
    
}
