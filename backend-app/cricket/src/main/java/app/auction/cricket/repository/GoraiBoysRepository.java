package app.auction.cricket.repository;

import app.auction.cricket.entity.GoraiBoys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoraiBoysRepository extends JpaRepository<GoraiBoys,Long> {
}
