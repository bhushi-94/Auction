package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SoldDto {
    private String teamName;
    private long bidPrice;
    private String playerName;
    private String plotNo;
    private String tshirt;
}
