package app.auction.cricket.repository;

import app.auction.cricket.entity.DrKhade;
import app.auction.cricket.entity.MarathaWarriors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarathaWarriorsRepository extends JpaRepository<MarathaWarriors,Long> {
}
