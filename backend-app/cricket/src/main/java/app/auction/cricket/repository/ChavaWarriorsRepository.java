package app.auction.cricket.repository;

import app.auction.cricket.entity.ChavaWarriors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChavaWarriorsRepository extends JpaRepository<ChavaWarriors,Long> {
}
