package app.auction.cricket.repository;

import app.auction.cricket.entity.GoraiMaveriks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoraiMaveriksRepository extends JpaRepository<GoraiMaveriks, Long> {
}
