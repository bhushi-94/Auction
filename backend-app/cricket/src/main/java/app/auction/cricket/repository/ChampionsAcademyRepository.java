package app.auction.cricket.repository;

import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.ChampionsAcademy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChampionsAcademyRepository extends JpaRepository<ChampionsAcademy, Long> {
}
