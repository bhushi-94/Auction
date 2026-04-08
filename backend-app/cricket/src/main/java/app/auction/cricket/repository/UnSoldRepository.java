package app.auction.cricket.repository;

import app.auction.cricket.entity.UnSoldMembers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnSoldRepository extends JpaRepository<UnSoldMembers,Long> {
}
