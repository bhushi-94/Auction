package app.auction.cricket.serviceimpl;

import app.auction.cricket.dto.AuctionList;
import app.auction.cricket.dto.AuctionMemberList;
import app.auction.cricket.dto.OwnerTeamDto;
import app.auction.cricket.dto.VirtualMoneyDto;
import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.Owner;
import app.auction.cricket.entity.Team;
import app.auction.cricket.entity.UnSoldMembers;
import app.auction.cricket.repository.AuctionStackRepository;
import app.auction.cricket.repository.OwnerRepository;
import app.auction.cricket.repository.TeamRepository;
import app.auction.cricket.repository.UnSoldRepository;
import app.auction.cricket.service.AdminService;
import app.auction.cricket.util.ImageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    AuctionStackRepository auctionStackRepository;

    @Autowired
    TeamRepository teamRepository;

    @Autowired
    OwnerRepository ownerRepository;

    @Override
    public AuctionMember addMember(MultipartFile memberPhoto, String memberName, String memberSkill, String tshirt, String plotNo, String imgUrl) {
        AuctionMember auctionStack = new AuctionMember();
        try{
            auctionStack.setAuctionMemberName(memberName);
            auctionStack.setAuctionMemberSkill(memberSkill);
            auctionStack.setImageData(ImageUtil.compressImage(memberPhoto.getBytes()));
            auctionStack.setBasePrice(1000);
            auctionStack.setTshirt(tshirt);
            auctionStack.setPlotNo(plotNo);
            auctionStack = auctionStackRepository.save(auctionStack);
        } catch (IOException io) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return auctionStack;
    }

    @Override
    public byte[] downloadImage(String memberName){
        Optional<AuctionMember> imageData = auctionStackRepository.findByAuctionMemberName(memberName);
        return ImageUtil.decompressImage(imageData.get().getImageData());
    }

    @Override
    public List<AuctionMemberList> getAllMembers() {
        List<AuctionMember> members = auctionStackRepository.findAll();
        List<AuctionMemberList> auctionMemberLists = new ArrayList<>();
        for(AuctionMember member : members) {
            AuctionMemberList auctionMemberList = new AuctionMemberList();
            auctionMemberList.setAuctionMemberId(member.getAuctionMemberId());
            auctionMemberList.setAuctionMemberName(member.getAuctionMemberName());
            auctionMemberList.setAuctionMemberSkill(member.getAuctionMemberSkill());
            auctionMemberList.setBasePrice(member.getBasePrice());
            auctionMemberList.setTshirt(member.getTshirt());
            auctionMemberList.setPlotNo(member.getPlotNo());
            auctionMemberLists.add(auctionMemberList);
        }

        return auctionMemberLists;
    }

    @Override
    public OwnerTeamDto addOwnerTeam(String ownerName, String ownerGender, String teamName, MultipartFile teamLogo) {
        OwnerTeamDto ownerTeamDto = new OwnerTeamDto();
        Owner owner = new Owner();
        Team team = new Team();
        try{
            team.setTeamName(teamName);
            team.setTeamSize(11);
            team.setImageData(ImageUtil.compressImage(teamLogo.getBytes()));

            Team newTeam = teamRepository.save(team);

            owner.setOwnerName(ownerName);
            owner.setOwnerGender(ownerGender);
            owner.setOwnerAge(28);
            owner.setVirtualMoney(100000);
            owner.setTeam(newTeam);

            owner = ownerRepository.save(owner);

            ownerTeamDto.setOwnerName(owner.getOwnerName());
            ownerTeamDto.setOwnerGender(owner.getOwnerGender());
            ownerTeamDto.setTeamName(owner.getTeam().getTeamName());
        } catch(IOException io){
            return null;
        } catch(Exception e){
            e.printStackTrace();
        }
        return ownerTeamDto;
    }

    @Override
    public byte[] downloadTeamLogo(String teamName) {
        Optional<Team> imageData = teamRepository.findByTeamName(teamName);
        return ImageUtil.decompressImage(imageData.get().getImageData());
    }

    @Override
    public List<OwnerTeamDto> getAllOwnerTeam() {
        List<OwnerTeamDto> ownerTeamDtos = new ArrayList<>();
        List<Owner> owners = ownerRepository.findAll();
        for(Owner owner: owners) {
            OwnerTeamDto ownerTeamDto = new OwnerTeamDto();
            ownerTeamDto.setOwnerId(owner.getOwnerId());
            ownerTeamDto.setOwnerName(owner.getOwnerName());
            ownerTeamDto.setOwnerGender(owner.getOwnerGender());
            ownerTeamDto.setVirtualMoney(owner.getVirtualMoney());
            ownerTeamDto.setTeamName(owner.getTeam().getTeamName());
            ownerTeamDtos.add(ownerTeamDto);
        }

        return ownerTeamDtos;
    }

    @Override
    public AuctionMember getMemberByName(String memberName) {
        Optional<AuctionMember> auctionMember = auctionStackRepository.findByAuctionMemberName(memberName);
        System.out.println(auctionMember.get());
        if (auctionMember.isPresent()) {
            return auctionMember.get();
        } else {
            return null;  // Not recommended in modern Spring apps
        }
//        return auctionMember.get();
    }
    @Override
    public AuctionList getMemberByNameNew(String memberName) {
        AuctionList auctionList = new AuctionList();
//        Optional<AuctionMember> auctionMember = auctionStackRepository.findByAuctionMemberName(memberName);
//        auctionList.setAuctionMemberId(auctionMember.get().getAuctionMemberId());
//        auctionList.setAuctionMemberName(auctionMember.get().getAuctionMemberName());
//        auctionList.setAuctionMemberSkill(auctionMember.get().getAuctionMemberSkill());
//        auctionList.setBasePrice(auctionMember.get().getBasePrice());
//        auctionList.setImageData(ImageUtil.decompressImage(auctionMember.get().getImageData()));

        return auctionList;
    }

    @Override
    public List<VirtualMoneyDto> getOwnerVirtualMoney() {
        List<Owner> owners = ownerRepository.findAll();
        List<VirtualMoneyDto> virtualMoneyList = new ArrayList<>();
        for (Owner owner : owners) {
            VirtualMoneyDto virtualMoneyDto = new VirtualMoneyDto();
            virtualMoneyDto.setOwnerId(owner.getOwnerId());
            virtualMoneyDto.setOwnerName(owner.getOwnerName());
            virtualMoneyDto.setVirtualMoney(owner.getVirtualMoney());
            virtualMoneyList.add(virtualMoneyDto);
        }

        return virtualMoneyList;
    }
}
