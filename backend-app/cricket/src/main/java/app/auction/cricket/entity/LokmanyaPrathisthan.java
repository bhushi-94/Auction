package app.auction.cricket.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LokmanyaPrathisthan {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String playerName;
    private String plotNo;
    private String tshirt;
    private long bidPrice;
}
