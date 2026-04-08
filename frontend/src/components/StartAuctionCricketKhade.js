import React, { useEffect, useState } from "react";
import axios from "axios";
import { DataGrid, GridRowsProp, GridColDef } from "@mui/x-data-grid";
import jwt_decode from "jwt-decode";
import { Modal } from "@mui/material";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";
import T1 from "../images/T1.png";
import T2 from "../images/T2.png";
import T3 from "../images/T3.png";
import T4 from "../images/T4.png";
import T5 from "../images/T5.png";
import T6 from "../images/T6.png";
import T7 from "../images/T7.png";
import T8 from "../images/T8.png";
import SoldImage from "../images/Sold.png";
import ReactModal from "react-modal";
import IFrame from "./IFrame";
// import Background from "../images/Navdeep_symbol_2.png";

const StartAuctionCricketKhade = () => {
  const [bidPrice, setBidPrice] = useState(100);
  const [memberStack, setMemberStack] = useState(null); //here
  const [error, setError] = useState("");
  const [currentMemberThread, setCurrentMemberThread] = useState(null);
  const [memberName, setMemberName] = useState("");
  const [memberSkill, setMemberSkill] = useState("");
  const [basePrice, setBasePrice] = useState(0);
  const [tshirt, setTshirt] = useState("");
  const [plotNo, setPlotNo] = useState("");
  const [memberPhoto, setMemberPhoto] = useState(null);
  const [currentBiddingTeam, setCurrentBiddingTeam] = useState("");
  const [currentBid, setCurrentBid] = useState(1000);
  const [virtualMoneyData, setVirtualMoneyData] = useState([]);
  const [role, setRole] = useState("");
  const [orgPhoto, setOrgPhoto] = useState("");
  const [soldDiv, setSoldDiv] = useState("false");
  const [showModal, setShowModal] = useState(false);
  const [showUnsoldModal, setShowUnsoldModal] = useState(false);
  const [marqueeList, setMarqueeList] = useState("");

  const handleClose = () => {
    setShowModal(false);
    window.location.reload();
  };
  const handleShow = () => setShowModal(true);

  const handleUnsoldShow = () => setShowUnsoldModal(true);

  const handleUnsoldClose = () => {
    setShowUnsoldModal(false);
    window.location.reload();
  };

  const getListMarquee = async () => {
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };

      const res = await axios.get(
        // "http://localhost:9090/AuctionApp/getMarqueeList",
        "http://localhost:9091/AuctionApp/getMarqueeList",
        customConfig
      );
      console.log("getListMarquee");
      console.log(res.data.data);
      setMarqueeList("SOLD TILL NOW:  " + res.data.data);
    } catch (errors) {
      setError(errors.message);
    }
  };

  const customStyles = {
    content: {
      top: "35%",
      left: "50%",
      right: "auto",
      bottom: "auto",
      marginRight: "-50%",
      // width: "60%",
      transform: "translate(-40%, -10%)",
      backgroundColor: "Red",
      color: "antiquewhite",
      fontFamily: "cursive",
      textAlign: "center",
    },
  };

  const gridStyle = {
    color: "honeydew",
    // coral
  };

  const changeBidPrice = (e) => {
    if (e.target.value === "100") {
      setBidPrice(100);
      // alert("Bidding Value Changes to: 100");
    } else if (e.target.value === "500") {
      setBidPrice(500);
      // alert("Bidding Value Changes to: 500");
    } else if (e.target.value === "1000") {
      setBidPrice(1000);
      // alert("Bidding Value Changes to: 1000");
    }
  };

  const nextMemberFromStack = () => {
    getMemberDetails();
  };

  const getMemberDetails = async () => {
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
      getMemberPhoto();
    } catch (errors) {
      setError(errors.message);
    }
  };

  const getMemberPhoto = async () => {
    // alert("inside getMemberPhoto");
    try {
      const imageUrl =
        "http://localhost:9091/AuctionApp/download/photo/" +
        memberStack.auctionMemberName;
      const res = await fetch(imageUrl);
      // setOrgPhoto(res);
      const imageBlob = await res.blob();
      setOrgPhoto(imageBlob);
      const imageObjectURL = URL.createObjectURL(imageBlob);
      setMemberPhoto(imageObjectURL);
    } catch (errors) {
      setError(errors.message);
    }
  };

  const bid = (e) => {
    setCurrentBid(currentBid + bidPrice);
    // setCurrentBiddingTeam(e.target.value);
    setCurrentBiddingTeam(e.currentTarget.value);
  };

  const biddown = (e) => {
    setCurrentBid(currentBid - bidPrice);
  };

  const sold = async () => {
    setSoldDiv("true");
    try {
      const form = new FormData();
      form.append("teamName", currentBiddingTeam);
      form.append("bidPrice", currentBid);
      form.append("playerName", memberName);
      form.append("tshirt", tshirt);
      form.append("plotNo", plotNo);
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };

      const response = await axios.post(
        "http://localhost:9091/AuctionApp/savePlayerAfterSold",
        form,
        customConfig
      );
      console.log(response.data.status);
      if (response.data.message === "Member Saved to Team") {
        // alert(
        //   memberName +
        //     " Sold to Team: " +
        //     currentBiddingTeam +
        //     " for Auction Amount: " +
        //     currentBid
        // );
        handleShow();
      } else {
        setError(
          "Something went wrong while adding member. Please contact System Administrator"
        );
      }
    } catch (errors) {}
  };

  const unsold = async () => {
    try {
      const form = new FormData();
      form.append("memberPhoto", orgPhoto);
      form.append("memberName", memberName);
      form.append("memberSkill", memberSkill);
      form.append("tshirt", tshirt);
      form.append("plotNo", plotNo);
      const customConfig = {
        headers: {
          "Content-Type": "multipart/form-data",
        },
      };
      const response = await axios.post(
        "http://localhost:9091/AuctionApp/addMemberToUnsoldStack",
        form,
        customConfig
      );
      console.log(response.data.status);
      if (response.data.message === "Auction Member Created successfully") {
        // alert("Member moved to unsold list");
        // window.location.reload();
        handleUnsoldShow();
      } else {
        setError(
          "Something went wrong while adding member to unsold list. Please contact System Administrator"
        );
      }
    } catch (errors) {
      setError(errors);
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
      console.log(res.data);
      console.log(res.data.data);
      if (res.data.message === "Member Stack") {
        setMemberStack(res.data.data);
      } else {
        alert(
          "Auction Ended, All members are placed with their respective teams"
        );
      }
      getListMarquee();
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

  const virtualMoneyColumns = [
    { field: "ownerName", headerName: "Owner Name", width: 200 },
    { field: "virtualMoney", headerName: "Auction Money", width: 200 },
  ];

  const getRole = () => {
    const token = localStorage.getItem("SavedToken");
    const decoded = jwt_decode(token);
    setRole(decoded.role);
    // alert(decoded.role);
  };

  const openImage = (memberPhoto) => {
    alert("Inside OpenImage");
    <IFrame imgpath={memberPhoto} />;
  };

  useEffect(() => {
    getRole();
    getApiData();
    getVirtualMoney();
  }, []);

  return (
    <div>
      {/* className="overlay" */}
      <div>
        {/* <div style={imageStyle}> */}
        {/* {error} */}
        <div style={{ position: "relative" }}>
          <div
            id="AuctionSetUp"
            style={{
              // position: "absolute",
              width: "18%",
              left: "25px",
              height: "55px",
              // border: "1px solid black",
              // display: "grid",
              // placeItems: "center",
            }}
          >
            <img
              src={leftlogo}
              alt="Naudeep logo"
              style={{ height: "145px", width: "150px" }}
            />
          </div>
          <div
            id="AuctionSetUp"
            style={{
              position: "absolute",
              width: "35%",
              left: "500px",
              height: "55px",
              // border: "1px solid black",
              display: "grid",
              placeItems: "center",
            }}
          ></div>
          <div
            id="AuctionSetUp"
            style={{
              top: "2px",
              position: "absolute",
              // width: "30%",
              left: "1170px",
              height: "55px",
              // border: "1px solid black",
              // display: "grid",
              placeItems: "stretch",
            }}
          >
            <img
              src={rightlogo}
              alt="Naudeep logo"
              style={{ height: "145px", width: "305px" }}
            />
          </div>
        </div>
        <h1 style={{ fontFamily: "cursive", color: "firebrick" }}>
          Welcome To Cricket Auction Khade
        </h1>
        <div style={{ position: "relative" }}>
          <div
            id="BidPriceDiv"
            style={{
              position: "absolute",
              top: "5px",
              width: "47%",
              left: "25px",
              height: "50px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              // background: "navy",
              background: "firebrick",
              color: "cyan",
              fontFamily: "cursive",
              fontSize: "large",
            }}
          >
            <b>Bid Price Increase By:</b>
            <select value={bidPrice} onChange={changeBidPrice}>
              <option value="100">100</option>
              <option value="500">500</option>
              <option value="1000">1000</option>
            </select>
          </div>
        </div>
        <div style={{ position: "relative" }}>
          <div
            id="MainDiv"
            style={{
              position: "absolute",
              top: "75px",
              width: "22%",
              left: "250px",
              height: "413px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              // background: "navy",
              background: "firebrick",
            }}
          >
            <div
              // onClick={openImage(memberPhoto)}
              style={{
                border: "1px solid black",
                borderRadius: "70px",
                height: "140px",
                width: "170px",
              }}
            >
              <a href={`${memberPhoto}`} target="_blank">
                {/* <a href={`${memberPhoto}`} target="photoFrame"> */}
                <img
                  src={memberPhoto}
                  alt="Photo"
                  style={{
                    width: "170px",
                    height: "140px",
                    borderRadius: "70px",
                  }}
                />
              </a>
            </div>
            <div
              style={{
                border: "1px solid black",
                height: "50px",
                width: "200px",
                color: "cyan",
                fontSize: "large",
              }}
            >
              <b>
                {memberName} - {memberSkill}
              </b>
            </div>
            <div
              style={{
                border: "1px solid black",
                height: "50px",
                width: "200px",
                color: "cyan",
                fontFamily: "cursive",
                fontSize: "large",
              }}
            >
              <b>Base Price</b> - <b>{basePrice}</b> <br /> <b>Plot No</b> -{" "}
              <b>{plotNo}</b>
            </div>
          </div>

          <div
            id="BiddingDiv"
            style={{
              position: "absolute",
              top: "75px",
              width: "22%",
              left: "640px",
              height: "410px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              // background: "navy",
              background: "firebrick",
              fontFamily: "cursive",
            }}
          >
            {" "}
            <div
              style={{
                border: "1px solid black",
                height: "100px",
                width: "300px",
                color: "cyan",
                fontSize: "large",
              }}
            >
              Current Bidder Team: <br />
              <span style={{ fontSize: "25px", color: "honeydew" }}>
                {/* coral */}
                <b>{currentBiddingTeam}</b>
              </span>
            </div>
            {soldDiv === "true" && (
              <div id="displaySold">
                <span
                  style={{
                    fontSize: "40px",
                    color: "deeppink",
                    fontSize: "large",
                  }}
                >
                  SOLD
                </span>
              </div>
            )}
            <div
              style={{
                border: "1px solid black",
                height: "100px",
                width: "300px",
                color: "cyan",
                fontSize: "large",
              }}
            >
              Current Bidding Price:
              <br />
              <span
                style={{
                  fontSize: "25px",
                  color: "honeydew",
                  // coral
                  fontFamily: "cursive",
                }}
              >
                <b>{currentBid}</b>
              </span>
            </div>
          </div>
          <div
            id="VirtualMoneyDiv"
            style={{
              position: "absolute",
              top: "5px",
              width: "27%",
              left: "1033px",
              height: "481px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              // backgroundColor: "navy",
              background: "firebrick",
              color: "cyan",
              fontSize: "large",
            }}
          >
            <DataGrid
              columns={virtualMoneyColumns}
              rows={virtualMoneyData}
              getRowId={(row) => row.ownerId}
              style={gridStyle}
            />
          </div>
        </div>
        {role === "ADMIN" && (
          <div style={{ position: "relative" }}>
            <div
              id="NextPlayer"
              style={{
                position: "absolute",
                top: "510px",
                width: "10%",
                left: "25px",
                height: "60px",
                border: "1px solid black",
                display: "grid",
                placeItems: "center",
                borderRadius: "16px",
                // background: "navy",
                background: "firebrick",
              }}
            >
              <button onClick={nextMemberFromStack}>Next Player Button</button>
            </div>
            <div
              id="BiddingButton"
              style={{
                position: "absolute",
                top: "510px",
                width: "70%",
                left: "200px",
                height: "60px",
                border: "1px solid black",
                display: "grid",
                // placeItems: "center",
                borderRadius: "16px",
                // backgroundColor: "navy",
                background: "firebrick",
              }}
            >
              <div style={{ position: "relative", placeItems: "center" }}>
                <div
                  id="BidDown"
                  style={{
                    position: "absolute",
                    left: "10px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button onClick={biddown} value="Bid-Down">
                    Bid Down
                  </button>
                </div>
                <div
                  id="T1"
                  style={{
                    position: "absolute",
                    left: "190px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Champions Academy"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T1}
                      alt="Team 1"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Champions Academy
                  </button>
                </div>
                <div
                  id="T2"
                  style={{
                    position: "absolute",
                    left: "290px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Dr.Khade 11"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T2}
                      alt="Team 2"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Dr Khade 11
                  </button>
                </div>
                <div
                  id="T3"
                  style={{
                    position: "absolute",
                    left: "390px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Gorai Super Kings"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T3}
                      alt="Team 3"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Gorai Super Kings
                  </button>
                </div>
                <div
                  id="T4"
                  style={{
                    position: "absolute",
                    left: "490px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Avni Enterprises"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T4}
                      alt="Team 4"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Avni Enterprises
                  </button>
                </div>
                <div
                  id="T5"
                  style={{
                    position: "absolute",
                    left: "590px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="AK 11"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T5}
                      alt="Team 5"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    AK 11
                  </button>
                </div>
                <div
                  id="T6"
                  style={{
                    position: "absolute",
                    left: "690px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Swing Things"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T6}
                      alt="Team 6"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Swing Things
                  </button>
                </div>
                <div
                  id="T7"
                  style={{
                    position: "absolute",
                    left: "790px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Mishra Construction"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T7}
                      alt="Team 7"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Mishra Construction
                  </button>
                </div>
                <div
                  id="T8"
                  style={{
                    position: "absolute",
                    left: "890px",
                    placeItems: "center",
                    // border: "1px solid black",
                    display: "grid",
                    height: "35px",
                    width: "50px",
                    top: "12px",
                  }}
                >
                  <button
                    onClick={bid}
                    value="Naudeep Boyz"
                    style={{ height: "35px", width: "70px" }}
                  >
                    {/* <img
                      src={T8}
                      alt="Team 8"
                      style={{ height: "100%", width: "100%" }}
                    /> */}
                    Naudeep Boyz
                  </button>
                </div>
              </div>
            </div>
            <div
              id="SoldButton"
              style={{
                position: "absolute",
                top: "510px",
                width: "10%",
                left: "1290px",
                height: "60px",
                border: "1px solid black",
                display: "grid",
                placeItems: "center",
                borderRadius: "16px",
                // backgroundColor: "navy",
                background: "firebrick",
              }}
            >
              <button onClick={sold} style={{ width: "70px" }}>
                Sold
              </button>
              <button onClick={unsold} style={{ width: "70px" }}>
                Un Sold
              </button>
            </div>
          </div>
        )}

        {/* <Button variant="primary" onClick={handleShow}>
        Launch demo modal
      </Button> */}
        <ReactModal isOpen={showModal} style={customStyles}>
          {/* <img
          src={memberPhoto}
          alt="Photo"
          style={{ width: "170px", height: "140px", borderRadius: "70px" }}
        />  */}
          <img
            src={memberPhoto}
            alt="Photo"
            style={{ width: "170px", height: "140px", borderRadius: "70px" }}
          />
          <img
            src={SoldImage}
            alt="Photo"
            style={{
              width: "170px",
              height: "140px",
              borderRadius: "70px",
            }}
          />
          <br />
          {memberName} Sold to Team: {currentBiddingTeam} for Auction Amount:{" "}
          {currentBid}
          <br />
          <p style={{ textAlign: "right" }}>
            <button onClick={handleClose}>Close</button>
          </p>
        </ReactModal>
        <ReactModal isOpen={showUnsoldModal} style={customStyles}>
          Member moved to unsold list
          <p style={{ textAlign: "right" }}>
            <button onClick={handleUnsoldClose}>Close</button>
          </p>
        </ReactModal>
      </div>
      <div style={{ position: "relative", paddingLeft: "2%" }}>
        <div
          style={{
            position: "absolute",
            top: "600px",
            width: "94%",
            backgroundColor: "white",
            fontFamily: "cursive",
            color: "firebrick",
          }}
        >
          <marquee>{marqueeList}</marquee>
        </div>
      </div>
      {/* <iframe name="photoFrame" title="Photo Frame"></iframe> */}
    </div>
  );
};

export default StartAuctionCricketKhade;
