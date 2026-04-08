package app.auction.cricket.serviceimpl;

import app.auction.cricket.dto.SoldDto;
import app.auction.cricket.dto.TeamDto;
import app.auction.cricket.entity.*;
import app.auction.cricket.repository.*;
import app.auction.cricket.service.SoldService;
import app.auction.cricket.util.ImageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SoldServiceImpl implements SoldService {

    @Autowired
    PanthersRepository panthersRepository;

    @Autowired
    RisingStarRepository risingStarRepository;

    @Autowired
    RoyalStrikersRepository royalStrikersRepository;

    @Autowired
    SmashersRepository smashersRepository;

    @Autowired
    UmumbaRepository umumbaRepository;

    @Autowired
    YoBoysRepository yoBoysRepository;

    @Autowired
    YoungisthanNaudeepRepository youngisthanNaudeepRepository;

    @Autowired
    ZiddiMarathaRepository ziddiMarathaRepository;

    @Autowired
    OwnerRepository ownerRepository;

    @Autowired
    TeamRepository teamRepository;

    @Autowired
    AuctionStackRepository auctionStackRepository;

    @Autowired
    UnSoldRepository unSoldRepository;

    @Autowired
    MarqueeRepository marqueeRepository;

    //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE START    ::::::::::::::::::::::::::::::::::::
    @Autowired
    ManseWarriorRepository manseWarriorRepository;

    @Autowired
    NaudeepBoyzRepository naudeepBoyzRepository;

    @Autowired
    VDRepository vdRepository;

    @Autowired
    DrKhadeRepository drKhadeRepository;

    @Autowired
    VakratundaRepository vakratundaRepository;

    @Autowired
    SaptashrungiRepository saptashrungiRepository;

    @Autowired
    LokmanyaPrathisthanRepository lokmanyaPrathisthanRepository;

    @Autowired
    GoraiAmigosRepository goraiAmigosRepository;

    @Autowired
    ChampionsAcademyRepository championsAcademyRepository;

    @Autowired
    GoraiSuperKingsRepository goraiSuperKingsRepository;

    @Autowired
    AvniEnterprisesRepository avniEnterprisesRepository;

    @Autowired
    AKRepository akRepository;

    @Autowired
    SwingThingsRepository swingThingsRepository;

    @Autowired
    MishraConstructionsRepository mishraConstructionsRepository;

    @Autowired
    EktaRepository ektaRepository;

    @Autowired
    MarathaWarriorsRepository marathaWarriorsRepository;

    @Autowired
    GoraiBoysRepository goraiBoysRepository;

    @Autowired
    AKStrikersRepository akStrikersRepository;

    @Autowired
    CrazyBoysRepository crazyBoysRepository;

    @Autowired
    DhurandharBoysRepository dhurandharBoysRepository;

    @Autowired
    RajWarriorsRepository rajWarriorsRepository;

    @Autowired
    NJSTandaRepository njsTandaRepository;

    @Autowired
    ChavaWarriorsRepository chavaWarriorsRepository;

    @Autowired
    SK11Repository sk11Repository;

    @Autowired
    Hunter11Repository hunter11Repository;

    @Autowired
    GoraiMaveriksRepository goraiMaveriksRepository;
    //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE END    ::::::::::::::::::::::::::::::::::::

    @Override
    public SoldDto addMemberToRespectedTeam(SoldDto soldDto) {
        addSoldMemberToTeam(soldDto);
        deductVirtualMoney(soldDto);
        addPlayerToMarqueeList(soldDto);
        removeMemberFromStack(soldDto);
        return null;
    }

    private void addPlayerToMarqueeList(SoldDto soldDto) {
        MarqueeMember marqueeMember = new MarqueeMember();
        System.out.println(":::MARQUEE LIST::: "+ soldDto.getPlayerName()+":"+soldDto.getBidPrice()+"("+soldDto.getTeamName()+")");
        marqueeMember.setData(soldDto.getPlayerName()+":"+soldDto.getBidPrice()+"("+soldDto.getTeamName()+")");
        marqueeRepository.save(marqueeMember);
    }

    private void removeMemberFromStack(SoldDto soldDto) {
        Optional<AuctionMember> auctionMember = auctionStackRepository.findByAuctionMemberName(soldDto.getPlayerName());
        auctionStackRepository.deleteById(auctionMember.get().getAuctionMemberId());
    }

    private void deductVirtualMoney(SoldDto soldDto) {
        Optional<Team> team = teamRepository.findByTeamName(soldDto.getTeamName());
        Optional<Owner> ownerTeam = ownerRepository.findByTeam(team.get());
        long vm = ownerTeam.get().getVirtualMoney() - soldDto.getBidPrice();
        ownerTeam.get().setVirtualMoney(vm);
        ownerRepository.save(ownerTeam.get());

    }

    private void addSoldMemberToTeam(SoldDto soldDto) {
        if(soldDto.getTeamName().equalsIgnoreCase("U-Mumba")) {
            UMumba uMumba = new UMumba();
            uMumba.setPlayerName(soldDto.getPlayerName());
            uMumba.setPlotNo(soldDto.getPlotNo());
            uMumba.setTshirt(soldDto.getTshirt());
            uMumba.setBidPrice(soldDto.getBidPrice());
            umumbaRepository.save(uMumba);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Yo Boys")) {
            YoBoys yoBoys = new YoBoys();
            yoBoys.setPlayerName(soldDto.getPlayerName());
            yoBoys.setPlotNo(soldDto.getPlotNo());
            yoBoys.setTshirt(soldDto.getTshirt());
            yoBoys.setBidPrice(soldDto.getBidPrice());
            yoBoysRepository.save(yoBoys);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Youngisthan Naudeep")) {
            YoungisthanNaudeep youngisthanNaudeep =new YoungisthanNaudeep();
            youngisthanNaudeep.setPlayerName(soldDto.getPlayerName());
            youngisthanNaudeep.setPlotNo(soldDto.getPlotNo());
            youngisthanNaudeep.setTshirt(soldDto.getTshirt());
            youngisthanNaudeep.setBidPrice(soldDto.getBidPrice());
            youngisthanNaudeepRepository.save(youngisthanNaudeep);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Smashers")) {
            Smashers smashers = new Smashers();
            smashers.setPlayerName(soldDto.getPlayerName());
            smashers.setPlotNo(soldDto.getPlotNo());
            smashers.setTshirt(soldDto.getTshirt());
            smashers.setBidPrice(soldDto.getBidPrice());
            smashersRepository.save(smashers);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Ziddi Maratha")) {
            ZiddiMaratha ziddiMaratha = new ZiddiMaratha();
            ziddiMaratha.setPlayerName(soldDto.getPlayerName());
            ziddiMaratha.setPlotNo(soldDto.getPlotNo());
            ziddiMaratha.setTshirt(soldDto.getTshirt());
            ziddiMaratha.setBidPrice(soldDto.getBidPrice());
            ziddiMarathaRepository.save(ziddiMaratha);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Rising Star")) {
            RisingStar risingStar = new RisingStar();
            risingStar.setPlayerName(soldDto.getPlayerName());
            risingStar.setPlotNo(soldDto.getPlotNo());
            risingStar.setTshirt(soldDto.getTshirt());
            risingStar.setBidPrice(soldDto.getBidPrice());
            risingStarRepository.save(risingStar);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Royal Strikers")) {
            RoyalStrikers royalStrikers = new RoyalStrikers();
            royalStrikers.setPlayerName(soldDto.getPlayerName());
            royalStrikers.setPlotNo(soldDto.getPlotNo());
            royalStrikers.setTshirt(soldDto.getTshirt());
            royalStrikers.setBidPrice(soldDto.getBidPrice());
            royalStrikersRepository.save(royalStrikers);

        } else if(soldDto.getTeamName().equalsIgnoreCase("Panthers")) {
            Panthers panthers = new Panthers();
            panthers.setPlayerName(soldDto.getPlayerName());
            panthers.setPlotNo(soldDto.getPlotNo());
            panthers.setTshirt(soldDto.getTshirt());
            panthers.setBidPrice(soldDto.getBidPrice());
            panthersRepository.save(panthers);
        }


        //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE START    ::::::::::::::::::::::::::::::::::::
        else if(soldDto.getTeamName().equalsIgnoreCase("Manse Warrior")) {
            ManseWarrior manseWarriorDto = new ManseWarrior();
            manseWarriorDto.setPlayerName(soldDto.getPlayerName());
            manseWarriorDto.setPlotNo(soldDto.getPlotNo());
            manseWarriorDto.setTshirt(soldDto.getTshirt());
            manseWarriorDto.setBidPrice(soldDto.getBidPrice());
            manseWarriorRepository.save(manseWarriorDto);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Naudeep Boyz")) {
            NaudeepBoyz naudeepBoyz = new NaudeepBoyz();
            naudeepBoyz.setPlayerName(soldDto.getPlayerName());
            naudeepBoyz.setPlotNo(soldDto.getPlotNo());
            naudeepBoyz.setTshirt(soldDto.getTshirt());
            naudeepBoyz.setBidPrice(soldDto.getBidPrice());
            naudeepBoyzRepository.save(naudeepBoyz);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Dr.Khade 11")) {
            DrKhade drKhade = new DrKhade();
            drKhade.setPlayerName(soldDto.getPlayerName());
            drKhade.setPlotNo(soldDto.getPlotNo());
            drKhade.setTshirt(soldDto.getTshirt());
            drKhade.setBidPrice(soldDto.getBidPrice());
            drKhadeRepository.save(drKhade);
        } else if(soldDto.getTeamName().equalsIgnoreCase("VD 11")) {
            VD vd = new VD();
            vd.setPlayerName(soldDto.getPlayerName());
            vd.setPlotNo(soldDto.getPlotNo());
            vd.setTshirt(soldDto.getTshirt());
            vd.setBidPrice(soldDto.getBidPrice());
            vdRepository.save(vd);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Vakratunda")) {
            Vakratunda vakratunda = new Vakratunda();
            vakratunda.setPlayerName(soldDto.getPlayerName());
            vakratunda.setPlotNo(soldDto.getPlotNo());
            vakratunda.setTshirt(soldDto.getTshirt());
            vakratunda.setBidPrice(soldDto.getBidPrice());
            vakratundaRepository.save(vakratunda);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Saptashrungi")) {
            Saptashrungi saptashrungi = new Saptashrungi();
            saptashrungi.setPlayerName(soldDto.getPlayerName());
            saptashrungi.setPlotNo(soldDto.getPlotNo());
            saptashrungi.setTshirt(soldDto.getTshirt());
            saptashrungi.setBidPrice(soldDto.getBidPrice());
            saptashrungiRepository.save(saptashrungi);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Lokmanya Prathisthan")) {
            LokmanyaPrathisthan lokmanyaPrathisthan = new LokmanyaPrathisthan();
            lokmanyaPrathisthan.setPlayerName(soldDto.getPlayerName());
            lokmanyaPrathisthan.setPlotNo(soldDto.getPlotNo());
            lokmanyaPrathisthan.setTshirt(soldDto.getTshirt());
            lokmanyaPrathisthan.setBidPrice(soldDto.getBidPrice());
            lokmanyaPrathisthanRepository.save(lokmanyaPrathisthan);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Gorai Amigos")) {
            //decide karne ke baad
            GoraiAmigos goraiAmigos = new GoraiAmigos();
            goraiAmigos.setPlayerName(soldDto.getPlayerName());
            goraiAmigos.setPlotNo(soldDto.getPlotNo());
            goraiAmigos.setTshirt(soldDto.getTshirt());
            goraiAmigos.setBidPrice(soldDto.getBidPrice());
            goraiAmigosRepository.save(goraiAmigos);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Champions Academy")) {
            ChampionsAcademy championsAcademy = new ChampionsAcademy();
            championsAcademy.setPlayerName(soldDto.getPlayerName());
            championsAcademy.setPlotNo(soldDto.getPlotNo());
            championsAcademy.setTshirt(soldDto.getTshirt());
            championsAcademy.setBidPrice(soldDto.getBidPrice());
            championsAcademyRepository.save(championsAcademy);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Gorai Super Kings")) {
            GoraiSuperKings goraiSuperKings = new GoraiSuperKings();
            goraiSuperKings.setPlayerName(soldDto.getPlayerName());
            goraiSuperKings.setPlotNo(soldDto.getPlotNo());
            goraiSuperKings.setTshirt(soldDto.getTshirt());
            goraiSuperKings.setBidPrice(soldDto.getBidPrice());
            goraiSuperKingsRepository.save(goraiSuperKings);
        } else if(soldDto.getTeamName().equalsIgnoreCase("Avni Enterprises")) {
            AvniEnterprises avniEnterprises = new AvniEnterprises();
            avniEnterprises.setPlayerName(soldDto.getPlayerName());
            avniEnterprises.setPlotNo(soldDto.getPlotNo());
            avniEnterprises.setTshirt(soldDto.getTshirt());
            avniEnterprises.setBidPrice(soldDto.getBidPrice());
            avniEnterprisesRepository.save(avniEnterprises);
        } else if (soldDto.getTeamName().equalsIgnoreCase("AK 11")) {
            AK ak = new AK();
            ak.setPlayerName(soldDto.getPlayerName());
            ak.setPlotNo(soldDto.getPlotNo());
            ak.setTshirt(soldDto.getTshirt());
            ak.setBidPrice(soldDto.getBidPrice());
            akRepository.save(ak);
        } else if (soldDto.getTeamName().equalsIgnoreCase("Swing Things")) {
            SwingThings swingThings = new SwingThings();
            swingThings.setPlayerName(soldDto.getPlayerName());
            swingThings.setPlotNo(soldDto.getPlotNo());
            swingThings.setTshirt(soldDto.getTshirt());
            swingThings.setBidPrice(soldDto.getBidPrice());
            swingThingsRepository.save(swingThings);
        } else if (soldDto.getTeamName().equalsIgnoreCase("Mishra Construction")) {
            MishraConstructions mishraConstructions = new MishraConstructions();
            mishraConstructions.setPlayerName(soldDto.getPlayerName());
            mishraConstructions.setPlotNo(soldDto.getPlotNo());
            mishraConstructions.setTshirt(soldDto.getTshirt());
            mishraConstructions.setBidPrice(soldDto.getBidPrice());
            mishraConstructionsRepository.save(mishraConstructions);
        } else if (soldDto.getTeamName().equalsIgnoreCase("Ekta")) {
            Ekta ekta = new Ekta();
            ekta.setPlayerName(soldDto.getPlayerName());
            ekta.setPlotNo(soldDto.getPlotNo());
            ekta.setTshirt(soldDto.getTshirt());
            ekta.setBidPrice(soldDto.getBidPrice());
            ektaRepository.save(ekta);
        } else if (soldDto.getTeamName().equalsIgnoreCase("Maratha Warriors")) {
            MarathaWarriors marathaWarriors = new MarathaWarriors();
            marathaWarriors.setPlayerName(soldDto.getPlayerName());
            marathaWarriors.setPlotNo(soldDto.getPlotNo());
            marathaWarriors.setTshirt(soldDto.getTshirt());
            marathaWarriors.setBidPrice(soldDto.getBidPrice());
            marathaWarriorsRepository.save(marathaWarriors);
        } else if (soldDto.getTeamName().equalsIgnoreCase("Gorai Boys")) {
            GoraiBoys goraiBoys = new GoraiBoys();
            goraiBoys.setPlayerName(soldDto.getPlayerName());
            goraiBoys.setPlotNo(soldDto.getPlotNo());
            goraiBoys.setTshirt(soldDto.getTshirt());
            goraiBoys.setBidPrice(soldDto.getBidPrice());
            goraiBoysRepository.save(goraiBoys);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("AK Strikers")) {
            AKStrikers akStrikers = new AKStrikers();
            akStrikers.setPlayerName(soldDto.getPlayerName());
            akStrikers.setPlotNo(soldDto.getPlotNo());
            akStrikers.setTshirt(soldDto.getTshirt());
            akStrikers.setBidPrice(soldDto.getBidPrice());
            akStrikersRepository.save(akStrikers);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Crazy Boys")) {
            CrazyBoys crazyBoys = new CrazyBoys();
            crazyBoys.setPlayerName(soldDto.getPlayerName());
            crazyBoys.setPlotNo(soldDto.getPlotNo());
            crazyBoys.setTshirt(soldDto.getTshirt());
            crazyBoys.setBidPrice(soldDto.getBidPrice());
            crazyBoysRepository.save(crazyBoys);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Dhurandhar Boys")) {
            DhurandharBoys dhurandharBoys = new DhurandharBoys();
            dhurandharBoys.setPlayerName(soldDto.getPlayerName());
            dhurandharBoys.setPlotNo(soldDto.getPlotNo());
            dhurandharBoys.setTshirt(soldDto.getTshirt());
            dhurandharBoys.setBidPrice(soldDto.getBidPrice());
            dhurandharBoysRepository.save(dhurandharBoys);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Raj Warriors")) {
            RajWarriors rajWarriors = new RajWarriors();
            rajWarriors.setPlayerName(soldDto.getPlayerName());
            rajWarriors.setPlotNo(soldDto.getPlotNo());
            rajWarriors.setTshirt(soldDto.getTshirt());
            rajWarriors.setBidPrice(soldDto.getBidPrice());
            rajWarriorsRepository.save(rajWarriors);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("NJS Tanda")) {
            NJSTanda njsTanda = new NJSTanda();
            njsTanda.setPlayerName(soldDto.getPlayerName());
            njsTanda.setPlotNo(soldDto.getPlotNo());
            njsTanda.setTshirt(soldDto.getTshirt());
            njsTanda.setBidPrice(soldDto.getBidPrice());
            njsTandaRepository.save(njsTanda);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Chava Warriors")) {
            ChavaWarriors chavaWarriors = new ChavaWarriors();
            chavaWarriors.setPlayerName(soldDto.getPlayerName());
            chavaWarriors.setPlotNo(soldDto.getPlotNo());
            chavaWarriors.setTshirt(soldDto.getTshirt());
            chavaWarriors.setBidPrice(soldDto.getBidPrice());
            chavaWarriorsRepository.save(chavaWarriors);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("SK11")) {
            SK11 sk11 = new SK11();
            sk11.setPlayerName(soldDto.getPlayerName());
            sk11.setPlotNo(soldDto.getPlotNo());
            sk11.setTshirt(soldDto.getTshirt());
            sk11.setBidPrice(soldDto.getBidPrice());
            sk11Repository.save(sk11);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Hunter11")) {
            Hunter11 hunter11 = new Hunter11();
            hunter11.setPlayerName(soldDto.getPlayerName());
            hunter11.setPlotNo(soldDto.getPlotNo());
            hunter11.setTshirt(soldDto.getTshirt());
            hunter11.setBidPrice(soldDto.getBidPrice());
            hunter11Repository.save(hunter11);
        }  else if (soldDto.getTeamName().equalsIgnoreCase("Gorai Maveriks")) {
            GoraiMaveriks goraiMaveriks = new GoraiMaveriks();
            goraiMaveriks.setPlayerName(soldDto.getPlayerName());
            goraiMaveriks.setPlotNo(soldDto.getPlotNo());
            goraiMaveriks.setTshirt(soldDto.getTshirt());
            goraiMaveriks.setBidPrice(soldDto.getBidPrice());
            goraiMaveriksRepository.save(goraiMaveriks);
        }
        //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE END    ::::::::::::::::::::::::::::::::::::
        else {
            throw new RuntimeException("Team Not Proper");
        }
    }

    @Override
    public List getPlayerListWrtTeam(String teamName) {

        List teanDtoList = new ArrayList();
        if(teamName.equalsIgnoreCase("U-Mumba")) {
            List<UMumba> uMumbas = umumbaRepository.findAll();
            for(UMumba umumba: uMumbas) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(umumba.getId());
                teamDto.setPlayerName(umumba.getPlayerName());
                teamDto.setTshirt(umumba.getTshirt());
                teamDto.setPlotNo(umumba.getPlotNo());
                teamDto.setBidPrice(umumba.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Yo Boys")) {
            List<YoBoys> yoBoys = yoBoysRepository.findAll();
            for(YoBoys yoBoy: yoBoys) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(yoBoy.getId());
                teamDto.setPlayerName(yoBoy.getPlayerName());
                teamDto.setTshirt(yoBoy.getTshirt());
                teamDto.setPlotNo(yoBoy.getPlotNo());
                teamDto.setBidPrice(yoBoy.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Youngisthan Naudeep")) {
            List<YoungisthanNaudeep> youngisthanNaudeeps = youngisthanNaudeepRepository.findAll();
            for(YoungisthanNaudeep youngisthanNaudeep: youngisthanNaudeeps) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(youngisthanNaudeep.getId());
                teamDto.setPlayerName(youngisthanNaudeep.getPlayerName());
                teamDto.setTshirt(youngisthanNaudeep.getTshirt());
                teamDto.setPlotNo(youngisthanNaudeep.getPlotNo());
                teamDto.setBidPrice(youngisthanNaudeep.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Smashers")) {
            List<Smashers> smashers = smashersRepository.findAll();
            for(Smashers smasher: smashers) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(smasher.getId());
                teamDto.setPlayerName(smasher.getPlayerName());
                teamDto.setTshirt(smasher.getTshirt());
                teamDto.setPlotNo(smasher.getPlotNo());
                teamDto.setBidPrice(smasher.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Ziddi Maratha")) {
            List<ZiddiMaratha> ziddiMarathas = ziddiMarathaRepository.findAll();
            for(ZiddiMaratha ziddiMaratha: ziddiMarathas) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(ziddiMaratha.getId());
                teamDto.setPlayerName(ziddiMaratha.getPlayerName());
                teamDto.setTshirt(ziddiMaratha.getTshirt());
                teamDto.setPlotNo(ziddiMaratha.getPlotNo());
                teamDto.setBidPrice(ziddiMaratha.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Rising Star")) {
            List<RisingStar> risingStars = risingStarRepository.findAll();
            for(RisingStar risingStar: risingStars) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(risingStar.getId());
                teamDto.setPlayerName(risingStar.getPlayerName());
                teamDto.setTshirt(risingStar.getTshirt());
                teamDto.setPlotNo(risingStar.getPlotNo());
                teamDto.setBidPrice(risingStar.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Royal Strikers")) {
            List<RoyalStrikers> royalStrikers = royalStrikersRepository.findAll();
            for(RoyalStrikers royalStriker: royalStrikers) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(royalStriker.getId());
                teamDto.setPlayerName(royalStriker.getPlayerName());
                teamDto.setTshirt(royalStriker.getTshirt());
                teamDto.setPlotNo(royalStriker.getPlotNo());
                teamDto.setBidPrice(royalStriker.getBidPrice());
                teanDtoList.add(teamDto);
            }

        } else if(teamName.equalsIgnoreCase("Panthers")) {
            List<Panthers> panthers = panthersRepository.findAll();
            for(Panthers panther: panthers) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(panther.getId());
                teamDto.setPlayerName(panther.getPlayerName());
                teamDto.setTshirt(panther.getTshirt());
                teamDto.setPlotNo(panther.getPlotNo());
                teamDto.setBidPrice(panther.getBidPrice());
                teanDtoList.add(teamDto);
            }

        }

        //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE START    ::::::::::::::::::::::::::::::::::::

        else if(teamName.equalsIgnoreCase("Manse Warrior")) {
            List<ManseWarrior> manseWarriors = manseWarriorRepository.findAll();
            for(ManseWarrior manseWarriors1: manseWarriors) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(manseWarriors1.getId());
                teamDto.setPlayerName(manseWarriors1.getPlayerName());
                teamDto.setTshirt(manseWarriors1.getTshirt());
                teamDto.setPlotNo(manseWarriors1.getPlotNo());
                teamDto.setBidPrice(manseWarriors1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Naudeep Boyz")) {
            List<NaudeepBoyz> naudeepBoyzs = naudeepBoyzRepository.findAll();
            for(NaudeepBoyz naudeepBoyz: naudeepBoyzs) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(naudeepBoyz.getId());
                teamDto.setPlayerName(naudeepBoyz.getPlayerName());
                teamDto.setTshirt(naudeepBoyz.getTshirt());
                teamDto.setPlotNo(naudeepBoyz.getPlotNo());
                teamDto.setBidPrice(naudeepBoyz.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Dr.Khade 11")) {
            List<DrKhade> drKhades = drKhadeRepository.findAll();
            for(DrKhade drKhade: drKhades) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(drKhade.getId());
                teamDto.setPlayerName(drKhade.getPlayerName());
                teamDto.setTshirt(drKhade.getTshirt());
                teamDto.setPlotNo(drKhade.getPlotNo());
                teamDto.setBidPrice(drKhade.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("VD 11")) {
            List<VD> vds = vdRepository.findAll();
            for(VD vd: vds) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(vd.getId());
                teamDto.setPlayerName(vd.getPlayerName());
                teamDto.setTshirt(vd.getTshirt());
                teamDto.setPlotNo(vd.getPlotNo());
                teamDto.setBidPrice(vd.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Vakratunda")) {
            List<Vakratunda> vakratundas = vakratundaRepository.findAll();
            for(Vakratunda vakratunda: vakratundas) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(vakratunda.getId());
                teamDto.setPlayerName(vakratunda.getPlayerName());
                teamDto.setTshirt(vakratunda.getTshirt());
                teamDto.setPlotNo(vakratunda.getPlotNo());
                teamDto.setBidPrice(vakratunda.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Saptashrungi")) {
            List<Saptashrungi> saptashrungis = saptashrungiRepository.findAll();
            for(Saptashrungi saptashrungi: saptashrungis) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(saptashrungi.getId());
                teamDto.setPlayerName(saptashrungi.getPlayerName());
                teamDto.setTshirt(saptashrungi.getTshirt());
                teamDto.setPlotNo(saptashrungi.getPlotNo());
                teamDto.setBidPrice(saptashrungi.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Lokmanya Prathisthan")) {
            List<LokmanyaPrathisthan> lokmanyaPrathisthans = lokmanyaPrathisthanRepository.findAll();
            for(LokmanyaPrathisthan lokmanyaPrathisthan: lokmanyaPrathisthans) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(lokmanyaPrathisthan.getId());
                teamDto.setPlayerName(lokmanyaPrathisthan.getPlayerName());
                teamDto.setTshirt(lokmanyaPrathisthan.getTshirt());
                teamDto.setPlotNo(lokmanyaPrathisthan.getPlotNo());
                teamDto.setBidPrice(lokmanyaPrathisthan.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if(teamName.equalsIgnoreCase("Gorai Amigos")) {
            List<GoraiAmigos> goraiAmigos = goraiAmigosRepository.findAll();
            for(GoraiAmigos goraiAmigo: goraiAmigos) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(goraiAmigo.getId());
                teamDto.setPlayerName(goraiAmigo.getPlayerName());
                teamDto.setTshirt(goraiAmigo.getTshirt());
                teamDto.setPlotNo(goraiAmigo.getPlotNo());
                teamDto.setBidPrice(goraiAmigo.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Champions Academy")) {
            List<ChampionsAcademy> championsAcademy = championsAcademyRepository.findAll();
            for(ChampionsAcademy ca: championsAcademy) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(ca.getId());
                teamDto.setPlayerName(ca.getPlayerName());
                teamDto.setTshirt(ca.getTshirt());
                teamDto.setPlotNo(ca.getPlotNo());
                teamDto.setBidPrice(ca.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Gorai Super Kings")) {
            List<GoraiSuperKings> goraiSuperKings = goraiSuperKingsRepository.findAll();
            for(GoraiSuperKings goraiSuperKing: goraiSuperKings) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(goraiSuperKing.getId());
                teamDto.setPlayerName(goraiSuperKing.getPlayerName());
                teamDto.setTshirt(goraiSuperKing.getTshirt());
                teamDto.setPlotNo(goraiSuperKing.getPlotNo());
                teamDto.setBidPrice(goraiSuperKing.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Avni Enterprises")) {
            List<AvniEnterprises> avniEnterprises = avniEnterprisesRepository.findAll();
            for(AvniEnterprises avniEnterprise: avniEnterprises) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(avniEnterprise.getId());
                teamDto.setPlayerName(avniEnterprise.getPlayerName());
                teamDto.setTshirt(avniEnterprise.getTshirt());
                teamDto.setPlotNo(avniEnterprise.getPlotNo());
                teamDto.setBidPrice(avniEnterprise.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("AK 11")) {
            List<AK> aks = akRepository.findAll();
            for(AK ak: aks) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(ak.getId());
                teamDto.setPlayerName(ak.getPlayerName());
                teamDto.setTshirt(ak.getTshirt());
                teamDto.setPlotNo(ak.getPlotNo());
                teamDto.setBidPrice(ak.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Swing Things")) {
            List<SwingThings> swingThings = swingThingsRepository.findAll();
            for(SwingThings swingThing: swingThings) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(swingThing.getId());
                teamDto.setPlayerName(swingThing.getPlayerName());
                teamDto.setTshirt(swingThing.getTshirt());
                teamDto.setPlotNo(swingThing.getPlotNo());
                teamDto.setBidPrice(swingThing.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Mishra Construction")) {
            List<MishraConstructions> mishraConstructions = mishraConstructionsRepository.findAll();
            for(MishraConstructions mishraConstruction: mishraConstructions) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(mishraConstruction.getId());
                teamDto.setPlayerName(mishraConstruction.getPlayerName());
                teamDto.setTshirt(mishraConstruction.getTshirt());
                teamDto.setPlotNo(mishraConstruction.getPlotNo());
                teamDto.setBidPrice(mishraConstruction.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Ekta")) {
            List<Ekta> ektas = ektaRepository.findAll();
            for(Ekta ekta: ektas) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(ekta.getId());
                teamDto.setPlayerName(ekta.getPlayerName());
                teamDto.setTshirt(ekta.getTshirt());
                teamDto.setPlotNo(ekta.getPlotNo());
                teamDto.setBidPrice(ekta.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Maratha Warriors")) {
            List<MarathaWarriors> marathaWarriors = marathaWarriorsRepository.findAll();
            for(MarathaWarriors marathaWarrior: marathaWarriors) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(marathaWarrior.getId());
                teamDto.setPlayerName(marathaWarrior.getPlayerName());
                teamDto.setTshirt(marathaWarrior.getTshirt());
                teamDto.setPlotNo(marathaWarrior.getPlotNo());
                teamDto.setBidPrice(marathaWarrior.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Gorai Boys")) {
            List<GoraiBoys> goraiBoys = goraiBoysRepository.findAll();
            for(GoraiBoys gBoys: goraiBoys) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(gBoys.getId());
                teamDto.setPlayerName(gBoys.getPlayerName());
                teamDto.setTshirt(gBoys.getTshirt());
                teamDto.setPlotNo(gBoys.getPlotNo());
                teamDto.setBidPrice(gBoys.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("AK Strikers")) {
            List<AKStrikers> akStrikers = akStrikersRepository.findAll();
            for(AKStrikers akStriker: akStrikers) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(akStriker.getId());
                teamDto.setPlayerName(akStriker.getPlayerName());
                teamDto.setTshirt(akStriker.getTshirt());
                teamDto.setPlotNo(akStriker.getPlotNo());
                teamDto.setBidPrice(akStriker.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Crazy Boys")) {
            List<CrazyBoys> crazyBoys = crazyBoysRepository.findAll();
            for(CrazyBoys caCrazyBoys1: crazyBoys) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(caCrazyBoys1.getId());
                teamDto.setPlayerName(caCrazyBoys1.getPlayerName());
                teamDto.setTshirt(caCrazyBoys1.getTshirt());
                teamDto.setPlotNo(caCrazyBoys1.getPlotNo());
                teamDto.setBidPrice(caCrazyBoys1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Dhurandhar Boys")) {
            List<DhurandharBoys> dhurandharBoys = dhurandharBoysRepository.findAll();
            for(DhurandharBoys dhurandharBoys1: dhurandharBoys) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(dhurandharBoys1.getId());
                teamDto.setPlayerName(dhurandharBoys1.getPlayerName());
                teamDto.setTshirt(dhurandharBoys1.getTshirt());
                teamDto.setPlotNo(dhurandharBoys1.getPlotNo());
                teamDto.setBidPrice(dhurandharBoys1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Raj Warriors")) {
            List<RajWarriors> rajWarriors = rajWarriorsRepository.findAll();
            for(RajWarriors rajWarriors1: rajWarriors) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(rajWarriors1.getId());
                teamDto.setPlayerName(rajWarriors1.getPlayerName());
                teamDto.setTshirt(rajWarriors1.getTshirt());
                teamDto.setPlotNo(rajWarriors1.getPlotNo());
                teamDto.setBidPrice(rajWarriors1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("NJS Tanda")) {
            List<NJSTanda> njsTandas = njsTandaRepository.findAll();
            for(NJSTanda tanda: njsTandas) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(tanda.getId());
                teamDto.setPlayerName(tanda.getPlayerName());
                teamDto.setTshirt(tanda.getTshirt());
                teamDto.setPlotNo(tanda.getPlotNo());
                teamDto.setBidPrice(tanda.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Chava Warriors")) {
            List<ChavaWarriors> chavaWarriors = chavaWarriorsRepository.findAll();
            for(ChavaWarriors chavaWarriors1: chavaWarriors) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(chavaWarriors1.getId());
                teamDto.setPlayerName(chavaWarriors1.getPlayerName());
                teamDto.setTshirt(chavaWarriors1.getTshirt());
                teamDto.setPlotNo(chavaWarriors1.getPlotNo());
                teamDto.setBidPrice(chavaWarriors1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("SK11")) {
            List<SK11> sk11s = sk11Repository.findAll();
            for(SK11 sk11: sk11s) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(sk11.getId());
                teamDto.setPlayerName(sk11.getPlayerName());
                teamDto.setTshirt(sk11.getTshirt());
                teamDto.setPlotNo(sk11.getPlotNo());
                teamDto.setBidPrice(sk11.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Hunter11")) {
            List<Hunter11> hunter11s = hunter11Repository.findAll();
            for(Hunter11 hunter11: hunter11s) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(hunter11.getId());
                teamDto.setPlayerName(hunter11.getPlayerName());
                teamDto.setTshirt(hunter11.getTshirt());
                teamDto.setPlotNo(hunter11.getPlotNo());
                teamDto.setBidPrice(hunter11.getBidPrice());
                teanDtoList.add(teamDto);
            }
        } else if (teamName.equalsIgnoreCase("Gorai Maveriks")) {
            List<GoraiMaveriks> goraiMaveriks = goraiMaveriksRepository.findAll();
            for(GoraiMaveriks goraiMaveriks1: goraiMaveriks) {
                TeamDto teamDto = new TeamDto();
                teamDto.setId(goraiMaveriks1.getId());
                teamDto.setPlayerName(goraiMaveriks1.getPlayerName());
                teamDto.setTshirt(goraiMaveriks1.getTshirt());
                teamDto.setPlotNo(goraiMaveriks1.getPlotNo());
                teamDto.setBidPrice(goraiMaveriks1.getBidPrice());
                teanDtoList.add(teamDto);
            }
        }


        //::::::::::::::::::::::::::::::::::::      INTER GORAI CODE END    ::::::::::::::::::::::::::::::::::::

        else {
            return null;
        }
        return teanDtoList;

    }

    @Override
    public SoldDto addMemberToUnsoldList(SoldDto soldDto) {
        removeMemberFromStack(soldDto);
        return null;
    }

    @Override
    public UnSoldMembers addMemberToUnsoldStack(MultipartFile memberPhoto, String memberName, String memberSkill, String tshirt, String plotNo) {
        UnSoldMembers unSoldMembers = new UnSoldMembers();
        try{
            unSoldMembers.setAuctionMemberName(memberName);
            unSoldMembers.setAuctionMemberSkill(memberSkill);
            unSoldMembers.setImageData(ImageUtil.compressImage(memberPhoto.getBytes()));
            unSoldMembers.setBasePrice(1000);
            unSoldMembers.setTshirt(tshirt);
            unSoldMembers.setPlotNo(plotNo);
            unSoldMembers = unSoldRepository.save(unSoldMembers);
        } catch (IOException io) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
        SoldDto soldDto = new SoldDto();
        soldDto.setTshirt(tshirt);
        soldDto.setPlayerName(memberName);
        soldDto.setPlotNo(plotNo);
        removeMemberFromStack(soldDto);
        return unSoldMembers;
    }

    @Override
    public String getMarqueeList() {
        StringBuilder sb = new StringBuilder();
        List<MarqueeMember> listData = marqueeRepository.findAll();
        int sizeList = listData.size();
        if(listData.isEmpty()) {
            return "No Player Sold Yet";
        } else {
            for(MarqueeMember marqueeMember: listData) {
                sizeList = sizeList - 1;
                if(sizeList > 0) {
                    sb.append("\t    ");
                    sb.append(marqueeMember.getData()+", \t    ");
                    sb.append("    \t");
                } else {
                    sb.append("\t    ");
                    sb.append(marqueeMember.getData()+" \t    ");
                    sb.append("    \t");
                }

            }
        }
        return sb.toString();
    }
}
