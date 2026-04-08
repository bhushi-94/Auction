package app.auction.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuctionList {
    private long auctionMemberId;
    private String auctionMemberName;
    private String auctionMemberSkill;
    private int basePrice;
    private byte[] imageData;
}
