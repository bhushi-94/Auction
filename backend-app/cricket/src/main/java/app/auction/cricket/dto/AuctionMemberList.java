package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuctionMemberList {
    private long auctionMemberId;
    private String auctionMemberName;
    private String auctionMemberSkill;
    private int basePrice;
    private String tshirt;
    private String plotNo;
}
