package app.auction.cricket.repository;

import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.MishraConstructions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MishraConstructionsRepository extends JpaRepository<MishraConstructions, Long> {
}
