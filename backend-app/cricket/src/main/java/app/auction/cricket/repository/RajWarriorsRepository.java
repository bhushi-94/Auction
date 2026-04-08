package app.auction.cricket.repository;

import app.auction.cricket.entity.RajWarriors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RajWarriorsRepository extends JpaRepository<RajWarriors, Long> {
}
