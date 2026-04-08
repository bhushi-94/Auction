package app.auction.cricket.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long ownerId;
    private String ownerName;
    private int ownerAge;
    private String ownerGender;
    private long virtualMoney;

    @OneToOne
    @JoinColumn(name="team_id")
    private Team team;
}
