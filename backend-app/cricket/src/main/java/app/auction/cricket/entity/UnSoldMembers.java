package app.auction.cricket.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnSoldMembers {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long auctionMemberId;
    private String auctionMemberName;
    private String auctionMemberSkill;
    private int basePrice;
    private String tshirt;
    private String plotNo;

    @Column(name ="auction_image_photo")
    @Lob
    private byte[] imageData;
}
