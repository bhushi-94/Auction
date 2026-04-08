package app.auction.cricket.service;

import app.auction.cricket.dto.AuctionMemberList;

import java.util.List;

public interface MemberStackService {

    List<AuctionMemberList> getGeneratedRMS();

    AuctionMemberList getRandomPlayerFromStack();


}
