package com._Angel.UnityBE.Features.Events;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com._Angel.UnityBE.Features.Events.Entities.EventEntity;


@Repository
public interface EventsRepository extends JpaRepository<EventEntity, Long>{
    
}
