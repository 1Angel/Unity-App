package com._Angel.UnityBE.Features.EventsTypes;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface EventsTypeRepository extends JpaRepository<EventTypeEntity, Long>{
    
    Optional<EventTypeEntity> findByName(String name);
}
