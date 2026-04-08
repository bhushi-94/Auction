import React from "react";
import { useNavigate } from "react-router-dom";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";

const AuctionSetup = () => {
  const navigate = useNavigate();
  const createMember = (e) => {
    navigate("/createMember");
  };
  const createOwnerTeam = (e) => {
    navigate("/createOwnerTeam");
  };
  const divStyling = {
    boxShadow: "1px 2px 9px #D6E7D9",
    margin: "1em",
    padding: "1em",
    textAlign: "center",
  };
  return (
    <div>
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
        Auction Setup
      </h1>
      <div style={{ position: "relative" }}>
        <div
          id="AuctionSetUp"
          style={{
            position: "absolute",
            top: "25px",
            width: "47%",
            left: "25px",
            height: "500px",
            border: "1px solid black",
            display: "grid",
            placeItems: "center",
            borderRadius: "16px",
            backgroundColor: "firebrick",
            color: "cyan",
          }}
          onClick={createMember}
        >
          <div style={divStyling}>Create Auction Member List</div>
        </div>

        <div
          id="createOwnerTeam"
          style={{
            position: "absolute",
            top: "25px",
            width: "47%",
            right: "25px",
            height: "500px",
            border: "1px solid black",
            display: "grid",
            placeItems: "center",
            borderRadius: "16px",
            backgroundColor: "firebrick",
            color: "cyan",
          }}
          onClick={createOwnerTeam}
        >
          <div style={divStyling}>Create Owner With Team</div>
        </div>
      </div>
    </div>
  );
};

export default AuctionSetup;
