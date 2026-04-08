package app.auction.cricket.repository;

import app.auction.cricket.entity.GoraiAmigos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoraiAmigosRepository extends JpaRepository<GoraiAmigos,Long> {
}
