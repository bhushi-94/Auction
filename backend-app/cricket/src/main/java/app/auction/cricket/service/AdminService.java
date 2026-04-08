package app.auction.cricket.service;

import app.auction.cricket.dto.AuctionList;
import app.auction.cricket.dto.AuctionMemberList;
import app.auction.cricket.dto.OwnerTeamDto;
import app.auction.cricket.dto.VirtualMoneyDto;
import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.Owner;
import app.auction.cricket.entity.UnSoldMembers;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AdminService {

    AuctionMember addMember(MultipartFile memberPhoto, String memberName, String memberSkill, String tshirt, String plotNo, String imgUrl);

    byte[] downloadImage(String memberName);

    List<AuctionMemberList> getAllMembers();

    OwnerTeamDto addOwnerTeam(String ownerName, String ownerGender, String teamName, MultipartFile teamLogo);

    byte[] downloadTeamLogo(String teamName);

    List<OwnerTeamDto> getAllOwnerTeam();

    AuctionMember getMemberByName(String memberName);

    AuctionList getMemberByNameNew(String memberName);

    List<VirtualMoneyDto> getOwnerVirtualMoney();


}
