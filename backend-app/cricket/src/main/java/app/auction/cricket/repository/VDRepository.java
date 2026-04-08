package app.auction.cricket.repository;

import app.auction.cricket.entity.VD;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VDRepository extends JpaRepository<VD,Long> {
}
