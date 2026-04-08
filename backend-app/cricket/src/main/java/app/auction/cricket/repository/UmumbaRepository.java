package app.auction.cricket.repository;

import app.auction.cricket.entity.Panthers;
import app.auction.cricket.entity.UMumba;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UmumbaRepository extends JpaRepository<UMumba,Long> {
}
