package app.auction.cricket.controller;

import app.auction.cricket.dto.SoldDto;
import app.auction.cricket.entity.UnSoldMembers;
import app.auction.cricket.service.SoldService;
import app.auction.cricket.util.GenericResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@RestController
public class SoldController {

    @Autowired
    SoldService soldService;

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.POST)
    @PostMapping("/savePlayerAfterSold")
    public GenericResponse saveMemberToTeam(@RequestBody SoldDto soldDto) {
        System.out.println("Request Came to save player");
        System.out.println(soldDto.getTeamName());
        System.out.println(soldDto.getBidPrice());
        System.out.println(soldDto.getPlayerName());
        System.out.println(soldDto.getTshirt());
        System.out.println(soldDto.getPlotNo());
        soldService.addMemberToRespectedTeam(soldDto);
        return new GenericResponse(HttpStatus.CREATED,"Member Saved to Team",new Date(),soldDto);
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/getPlayerListWrtTeam/{teamName}")
    public GenericResponse getPlayerListWrtTeam(@PathVariable String teamName) {
        List team = soldService.getPlayerListWrtTeam(teamName);
        return new GenericResponse(HttpStatus.OK,"Member Saved to Team",new Date(),team);
    }

    @PostMapping("/savePlayerAfterUnsold")
    public GenericResponse saveMemberToUnsoldList (@RequestBody SoldDto soldDto) {
        System.out.println("Request Came to save player");
        System.out.println(soldDto.getTeamName());
        System.out.println(soldDto.getBidPrice());
        System.out.println(soldDto.getPlayerName());
        System.out.println(soldDto.getTshirt());
        System.out.println(soldDto.getPlotNo());
        soldService.addMemberToUnsoldList(soldDto);
        return new GenericResponse(HttpStatus.CREATED,"Member Saved to Team",new Date(),soldDto);
    }


    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.POST)
    @PostMapping("/addMemberToUnsoldStack")
    public GenericResponse addMemberToUnsoldStack(@RequestPart MultipartFile memberPhoto, @RequestPart String memberName, @RequestPart String memberSkill, @RequestPart String tshirt, @RequestPart String plotNo) {
        System.out.println("In addMemberToStack");
        UnSoldMembers createdMember = soldService.addMemberToUnsoldStack(memberPhoto,memberName,memberSkill,tshirt,plotNo);
        if(createdMember == null) {
            return new GenericResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Error while creating new member for stack", new Date(), null);
        }
        return new GenericResponse(HttpStatus.CREATED, "Auction Member Created successfully", new Date(), createdMember);
//        return null;
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/getMarqueeList")
    public GenericResponse getMarqueeList() {
        String data = soldService.getMarqueeList();
        return new GenericResponse(HttpStatus.CREATED,"Member Saved to Team",new Date(),data);
    }

}
