package app.auction.cricket.serviceimpl;

import app.auction.cricket.dto.AuctionMemberList;
import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.repository.AuctionStackRepository;
import app.auction.cricket.service.MemberStackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class MemberStackServiceImpl implements MemberStackService {

    @Autowired
    AuctionStackRepository auctionStackRepository;

    @Override
    public List<AuctionMemberList> getGeneratedRMS() {
        List<AuctionMember> members = auctionStackRepository.findAll();
        List<AuctionMemberList> auctionMemberList = new ArrayList<>();

//        System.out.println("List at the beginning: "+members);
//        Random random = new Random();
//        for(int i=0; i< members.size(); i++) {
//            int randomIndex = random.nextInt(members.size());
//            AuctionMember member = members.get(randomIndex);
//            AuctionMemberList auctionMember = new AuctionMemberList();
//            auctionMember.setAuctionMemberId(member.getAuctionMemberId());
//            auctionMember.setAuctionMemberName(member.getAuctionMemberName());
//            auctionMember.setAuctionMemberSkill(member.getAuctionMemberSkill());
//            auctionMember.setBasePrice(member.getBasePrice());
//            auctionMemberList.add(auctionMember);
//            members.remove(randomIndex);
////            System.out.println(members);
//        }

        for (AuctionMember member: members) {
            AuctionMemberList auctionMember = new AuctionMemberList();
            auctionMember.setAuctionMemberId(member.getAuctionMemberId());
            auctionMember.setAuctionMemberName(member.getAuctionMemberName());
            auctionMember.setAuctionMemberSkill(member.getAuctionMemberSkill());
            auctionMember.setBasePrice(member.getBasePrice());
            auctionMemberList.add(auctionMember);
        }
        return auctionMemberList;
    }

    @Override
    public AuctionMemberList getRandomPlayerFromStack() {
        List<AuctionMember> members = auctionStackRepository.findAll();
        List<AuctionMemberList> auctionMemberList = new ArrayList<>();

        if(members.size() <= 0) {
            return null;
        } else {
            for (AuctionMember member: members) {
                AuctionMemberList auctionMember = new AuctionMemberList();
                auctionMember.setAuctionMemberId(member.getAuctionMemberId());
                auctionMember.setAuctionMemberName(member.getAuctionMemberName());
                auctionMember.setAuctionMemberSkill(member.getAuctionMemberSkill());
                auctionMember.setBasePrice(member.getBasePrice());
                auctionMemberList.add(auctionMember);
            }

            Random random = new Random();
            int randomIndex = random.nextInt(auctionMemberList.size());
            return auctionMemberList.get(randomIndex);
        }


    }


}
