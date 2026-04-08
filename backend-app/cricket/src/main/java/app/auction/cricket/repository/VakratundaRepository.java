package app.auction.cricket.repository;

import app.auction.cricket.entity.Vakratunda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VakratundaRepository extends JpaRepository<Vakratunda,Long> {
}
