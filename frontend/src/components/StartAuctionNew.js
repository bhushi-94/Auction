import React, { useEffect, useState } from "react";
import axios from "axios";
import { DataGrid, GridRowsProp, GridColDef } from "@mui/x-data-grid";

const StartAuctionNew = () => {
  const [bidPrice, setBidPrice] = useState(100);
  const [memberStack, setMemberStack] = useState(null); //here
  const [error, setError] = useState("");
  const [memberStackSize, setMemberStackSize] = useState(0);
  const [counterMemberStack, setCounterMemberStack] = useState(0);
  const [currentMemberThread, setCurrentMemberThread] = useState(null);
  const [memberName, setMemberName] = useState("");
  const [memberSkill, setMemberSkill] = useState("");
  const [basePrice, setBasePrice] = useState(0);
  const [tshirt, setTshirt] = useState("");
  const [plotNo, setPlotNo] = useState("");
  const [memberPhoto, setMemberPhoto] = useState(null);
  const [currentBiddingTeam, setCurrentBiddingTeam] = useState("");
  const [currentBid, setCurrentBid] = useState(0);
  const [virtualMoneyData, setVirtualMoneyData] = useState([]);

  const nextMemberFromStack = () => {
    // alert("Next Player Display");
    getMemberDetails();
  };

  const getMemberDetails = async () => {
    // alert("getMemberDetails");
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };

      console.log("before sending name: " + memberStack.auctionMemberName);
      const res = await axios.get(
        "http://localhost:9091/AuctionApp/download/" +
          memberStack.auctionMemberName,
        customConfig
      );
      console.log("getMemberDetails");
      console.log(res.data.data);
      setCurrentMemberThread(res.data.data);
      setMemberName(currentMemberThread.auctionMemberName);
      setMemberSkill(currentMemberThread.auctionMemberSkill);
      setBasePrice(currentMemberThread.basePrice);
      setTshirt(currentMemberThread.tshirt);
      setPlotNo(currentMemberThread.plotNo);
      console.log(res.data.data);

      //
    } catch (errors) {
      setError(errors.message);
    }

    try {
      const imageUrl =
        "http://localhost:9091/AuctionApp/download/photo/" +
        memberStack.auctionMemberName;
      const res = await fetch(imageUrl);
      const imageBlob = await res.blob();
      const imageObjectURL = URL.createObjectURL(imageBlob);
      setMemberPhoto(imageObjectURL);
    } catch (errors) {
      setError(errors.message);
    }
  };

  const getApiData = async () => {
    // alert("getting random player from stack");
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };
      const res = await axios.get(
        "http://localhost:9091/AuctionApp/generateRandomMemberStack",
        customConfig
      );
      console.log("getApiData:");
      console.log(res.data.data);
      setMemberStack(res.data.data);
      // setMemberStackSize(res.data.data.length);
    } catch (errors) {
      setError(errors.message);
    }
  };

  const getVirtualMoney = async () => {
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };
      const res = await axios.get(
        "http://localhost:9091/AuctionApp/getOwnerVirtualMoney",
        customConfig
      );
      console.log("Virtual Money:");
      console.log(res.data.data);
      setVirtualMoneyData(res.data.data);
    } catch (errors) {
      setError(errors.message);
    }
  };
  useEffect(() => {
    getApiData();
    getVirtualMoney();
  }, []);
  return (
    <div>
      <div>Start Auction New</div>
      <button onClick={nextMemberFromStack}>Next Player Button</button>
      <br />
      Name:{memberName}
      <br />
      Photo:
      <img src={memberPhoto} alt="Member Photo" />
      <br />
      Skill:{memberSkill}
      <br />
      tshirt:{tshirt} <br />
    </div>
  );
};

export default StartAuctionNew;
