package app.auction.cricket.repository;

import app.auction.cricket.entity.Panthers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PanthersRepository extends JpaRepository<Panthers,Long> {
}
