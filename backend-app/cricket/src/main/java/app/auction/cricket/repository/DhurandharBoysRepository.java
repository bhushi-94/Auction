package app.auction.cricket.repository;

import app.auction.cricket.entity.DhurandharBoys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DhurandharBoysRepository extends JpaRepository<DhurandharBoys, Long> {
}
