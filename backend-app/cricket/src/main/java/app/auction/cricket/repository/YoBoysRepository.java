package app.auction.cricket.repository;

import app.auction.cricket.entity.Panthers;
import app.auction.cricket.entity.YoBoys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YoBoysRepository extends JpaRepository<YoBoys,Long> {
}
