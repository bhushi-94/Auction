package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VirtualMoneyDto {

    private long ownerId;
    private String ownerName;
    private long VirtualMoney;
}
