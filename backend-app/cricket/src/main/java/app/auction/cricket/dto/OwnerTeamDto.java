package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OwnerTeamDto {
    private long ownerId;
    private String ownerName;
    private String ownerGender;
    private long virtualMoney;
    private String teamName;
}
