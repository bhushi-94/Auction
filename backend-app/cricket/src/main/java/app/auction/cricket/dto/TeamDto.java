package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamDto {
    private long id;
    private String playerName;
    private String plotNo;
    private String tshirt;
    private long bidPrice;
}
