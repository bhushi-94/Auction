package app.auction.cricket.repository;

import app.auction.cricket.entity.Panthers;
import app.auction.cricket.entity.RoyalStrikers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoyalStrikersRepository extends JpaRepository<RoyalStrikers,Long> {
}
