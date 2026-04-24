package Vallegrande.Arenas.angel.repository;

import Vallegrande.Arenas.angel.model.StreamingService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StreamingServiceRepository extends JpaRepository<StreamingService, Long> {
}