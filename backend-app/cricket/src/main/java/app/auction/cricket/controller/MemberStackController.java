package app.auction.cricket.controller;

import app.auction.cricket.dto.AuctionMemberList;
import app.auction.cricket.service.MemberStackService;
import app.auction.cricket.util.GenericResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
public class MemberStackController {

    @Autowired
    MemberStackService randomMemberStackService;

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/generateMemberStack")
    public GenericResponse getGeneratedRMS() {
        List<AuctionMemberList> auctionMemberLists = randomMemberStackService.getGeneratedRMS();
        return new GenericResponse(HttpStatus.OK, "Member Stack", new Date(), auctionMemberLists);
    }

    @CrossOrigin(origins = "http://localhost:3000",methods = RequestMethod.GET)
    @GetMapping("/generateRandomMemberStack")
    public GenericResponse getRandomPlayerFromStack() {
        AuctionMemberList auctionMember = randomMemberStackService.getRandomPlayerFromStack();
        if(auctionMember == null) {
            return new GenericResponse(HttpStatus.OK, "Member Stack Empty", new Date(), null);
        }
        return new GenericResponse(HttpStatus.OK, "Member Stack", new Date(), auctionMember);
    }


}
