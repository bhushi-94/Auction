package app.auction.cricket.repository;

import app.auction.cricket.entity.Panthers;
import app.auction.cricket.entity.ZiddiMaratha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZiddiMarathaRepository extends JpaRepository<ZiddiMaratha,Long> {
}
