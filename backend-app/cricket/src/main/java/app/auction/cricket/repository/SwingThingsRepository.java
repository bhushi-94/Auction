package app.auction.cricket.repository;

import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.SwingThings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SwingThingsRepository extends JpaRepository<SwingThings,Long> {
}
