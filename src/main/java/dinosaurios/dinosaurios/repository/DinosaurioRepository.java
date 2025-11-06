package dinosaurios.dinosaurios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import dinosaurios.dinosaurios.entity.Dinosaurio;

public interface DinosaurioRepository extends JpaRepository<Dinosaurio, Integer> {
    
}
