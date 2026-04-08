package app.auction.cricket.service;

import app.auction.cricket.dto.SoldDto;
import app.auction.cricket.entity.UnSoldMembers;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SoldService {
    public SoldDto addMemberToRespectedTeam(SoldDto soldDto);

    List getPlayerListWrtTeam(String teamName);

    SoldDto addMemberToUnsoldList(SoldDto soldDto);

    UnSoldMembers addMemberToUnsoldStack(MultipartFile memberPhoto, String memberName, String memberSkill, String tshirt, String plotNo);

    String getMarqueeList();
}
