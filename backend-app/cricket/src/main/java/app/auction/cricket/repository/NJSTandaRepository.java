package app.auction.cricket.repository;

import app.auction.cricket.entity.NJSTanda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NJSTandaRepository extends JpaRepository<NJSTanda, Long> {
}
