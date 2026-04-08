package app.auction.cricket.repository;

import app.auction.cricket.entity.Owner;
import app.auction.cricket.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.lang.annotation.Native;
import java.util.Optional;

@Repository
public interface OwnerRepository extends JpaRepository<Owner,Long> {
//    Optional<Team> findByTeamName(String teamName);



    Optional<Owner> findByTeam(Team team);

    @Query(value = "select * from owner o inner join team t on o.team_id = t.team_id where team_name \\:=teamName", nativeQuery = true)
    Optional<Owner> findByTeamName(String teamName);
}
