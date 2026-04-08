package app.auction.cricket.repository;

import app.auction.cricket.entity.AK;
import app.auction.cricket.entity.AKStrikers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AKStrikersRepository extends JpaRepository<AKStrikers,Long> {
}
