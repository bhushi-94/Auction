package app.auction.cricket.repository;

import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.GoraiSuperKings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GoraiSuperKingsRepository extends JpaRepository<GoraiSuperKings, Long> {
}
