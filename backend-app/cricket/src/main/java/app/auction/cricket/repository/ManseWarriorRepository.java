package app.auction.cricket.repository;

import app.auction.cricket.entity.ManseWarrior;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ManseWarriorRepository extends JpaRepository<ManseWarrior,Long> {
}
