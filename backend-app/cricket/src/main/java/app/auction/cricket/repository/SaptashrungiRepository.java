package app.auction.cricket.repository;

import app.auction.cricket.entity.Saptashrungi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaptashrungiRepository extends JpaRepository<Saptashrungi,Long> {
}
