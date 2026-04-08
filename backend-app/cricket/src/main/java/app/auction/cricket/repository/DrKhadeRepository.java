package app.auction.cricket.repository;

import app.auction.cricket.entity.DrKhade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DrKhadeRepository extends JpaRepository<DrKhade,Long> {
}
