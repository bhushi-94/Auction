package app.auction.cricket.repository;

import app.auction.cricket.entity.AK;
import app.auction.cricket.entity.AuctionMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AKRepository extends JpaRepository<AK,Long> {

}
