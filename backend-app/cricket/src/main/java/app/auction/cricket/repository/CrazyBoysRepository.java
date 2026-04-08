package app.auction.cricket.repository;

import app.auction.cricket.entity.CrazyBoys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CrazyBoysRepository extends JpaRepository<CrazyBoys, Long> {
}
