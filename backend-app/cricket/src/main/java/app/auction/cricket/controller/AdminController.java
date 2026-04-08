package app.auction.cricket.controller;

import app.auction.cricket.dto.AuctionList;
import app.auction.cricket.dto.AuctionMemberList;
import app.auction.cricket.dto.OwnerTeamDto;
import app.auction.cricket.dto.VirtualMoneyDto;
import app.auction.cricket.entity.AuctionMember;
import app.auction.cricket.entity.Owner;
import app.auction.cricket.entity.UnSoldMembers;
import app.auction.cricket.service.AdminService;
import app.auction.cricket.util.GenericResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@RestController
public class AdminController {

    @Autowired
    AdminService adminService;

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.POST)
    @PostMapping("/addMember")
    public GenericResponse addMemberToStack(@RequestPart MultipartFile memberPhoto,@RequestPart String memberName,@RequestPart String memberSkill, @RequestPart String tshirt, @RequestPart String plotNo, @RequestPart String imgUrl) {
        System.out.println("In addMemberToStack" +imgUrl);
        AuctionMember createdMember = adminService.addMember(memberPhoto,memberName,memberSkill,tshirt,plotNo,imgUrl);
        if(createdMember == null) {
            return new GenericResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error while creating new member for stack", new Date(), null);
        }
        return new GenericResponse(HttpStatus.CREATED, "Auction Member Created successfully", new Date(), createdMember);
    }


    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/download/photo/{memberName}")
    public ResponseEntity<byte[]> downloadImage(@PathVariable String memberName) {
        byte[] image = adminService.downloadImage(memberName);
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png")).body(image);
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/download/{memberName}")
    public GenericResponse getMemberByName(@PathVariable String memberName) {
        AuctionMember auctionMember = adminService.getMemberByName(memberName);
        return new GenericResponse(HttpStatus.OK, "Member detail from stack", new Date(), auctionMember);
    }

//    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
//    @GetMapping("/download/{memberName}")
//    public ResponseEntity getMemberByName(@PathVariable String memberName) {
//        AuctionList auctionMember = adminService.getMemberByNameNew(memberName);
//        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png")).body(auctionMember);
//    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/getListOfMembers")
    public GenericResponse getAllMembers() {
        List<AuctionMemberList> members = adminService.getAllMembers();
        return new GenericResponse(HttpStatus.OK, "List Of Members in the Stack", new Date(), members);
    }


    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/getListOfOwnerTeam")
    public GenericResponse getAllOwnerTeam() {
        System.out.println("/getListOfOwnerTeam");
        List<OwnerTeamDto> members = adminService.getAllOwnerTeam();
        return new GenericResponse(HttpStatus.OK, "List Of Owners with team", new Date(), members);
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.POST)
    @PostMapping("/addOwnerTeam")
    public GenericResponse addOwnerTeam(
            @RequestPart String ownerName,
            @RequestPart String ownerGender,
            @RequestPart String teamName,
            @RequestPart MultipartFile teamLogo
            ) {
        OwnerTeamDto ownerTeamDto = adminService.addOwnerTeam(ownerName,ownerGender,teamName,teamLogo);
        return new GenericResponse(HttpStatus.OK, "Owner and Team Created, Owner assigned the Team", new Date(), ownerTeamDto);
    }

    @GetMapping("/download/teamlogo/{teamName}")
    public ResponseEntity<byte[]> getTeamLogo(@PathVariable String teamName) {
        byte[] image = adminService.downloadTeamLogo(teamName);
        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png")).body(image);
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/getOwnerVirtualMoney")
    public GenericResponse getOwnerVirtualMoney() {
        List<VirtualMoneyDto> virtualMoneyList = adminService.getOwnerVirtualMoney();
        return new GenericResponse(HttpStatus.OK,"Owners List with Virtual Money",new Date(),virtualMoneyList);
    }
}
