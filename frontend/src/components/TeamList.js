import React, { useEffect, useState } from "react";
import { DataGrid, GridRowsProp, GridColDef } from "@mui/x-data-grid";
import axios from "axios";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";
// import leftlogo from "../images/saptadeep_logo.png";
// import rightlogo from "../images/saptadeep_logo_2.png";

const TeamList = () => {
  const [teamName, setTeamName] = useState("--SELECT--");
  const [listOfMembers, setListOfMembers] = useState([]);
  const [error, setError] = useState("");

  const columnsNew = [
    // { field: "id", headerName: "Member ID", width: 100 },
    { field: "playerName", headerName: "Member Name", width: 250 },
    { field: "plotNo", headerName: "Plot No", width: 250 },
    { field: "tshirt", headerName: "T-Shirt Size", width: 250 },
    { field: "bidPrice", headerName: "Auction Bid", width: 250 },
  ];

  const getApiData = async () => {
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };
      const res = await axios.get(
        "http://localhost:9091/AuctionApp/getPlayerListWrtTeam/" + teamName,
        customConfig,
      );
      setListOfMembers(res.data.data);
      if (res.data.data != null) {
        console.log(res.data.data);
      } else {
        alert("Something went wrong. Please try after some time.");
      }
    } catch (errors) {
      setError(errors.message);
    }
  };

  const divStyling = {
    boxShadow: "1px 2px 9px #D6E7D9",
    margin: "1em",
    padding: "1em",
    textAlign: "center",
  };

  const getData = () => {
    if (teamName === "--SELECT--") {
      alert("Please Select Team!");
    } else {
      getApiData();
    }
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
      <h3 style={{ fontFamily: "cursive", color: "firebrick" }}>Team List</h3>
      <select value={teamName} onChange={(e) => setTeamName(e.target.value)}>
        <option value="--SELECT--">--SELECT--</option>
        {/* <option value="U-Mumba">U-Mumba</option> */}
        {/* <option value="Yo Boys">Yo Boys</option>
        {/* <option value="Youngisthan Naudeep">Youngisthan Naudeep</option> */}
        {/* <option value="Smashers">Smashers</option>
        <option value="Ziddi Maratha">Ziddi Maratha</option>
        <option value="Rising Star">Rising Star</option>
        <option value="Royal Strikers">Royal Strikers</option>
        <option value="Panthers">Panthers</option>  */}

        {/* <option value="--SELECT--">--SELECT--</option> */}
        <option value="Crazy Boys">Crazy Boys</option>
        <option value="Dhurandhar Boys">Dhurandhar Boys</option>
        <option value="Raj Warriors">Raj Warriors</option>
        <option value="NJS Tanda">NJS Tanda</option>
        <option value="Chava Warriors">Chava Warriors</option>
        <option value="SK11">SK11</option>
        <option value="Hunter11">Hunter11</option>
        <option value="Gorai Maveriks">Gorai Maveriks</option>
        {/* <option value="Champions Academy">Champions Academy</option>
        <option value="Dr.Khade 11">Dr.Khade 11</option>
        <option value="Naudeep Boyz">Naudeep Boyz</option>
        <option value="Gorai Super Kings">Gorai Super Kings</option>
        <option value="Avni Enterprises">Avni Enterprises</option>
        <option value="AK 11">AK 11</option>
        <option value="Swing Things">Swing Things</option>
        <option value="Mishra Construction">Mishra Construction</option> */}
      </select>
      <br />
      <button onClick={getData}>Get Team List</button>
      <h3 style={{ fontFamily: "cursive", color: "firebrick" }}>{teamName}</h3>
      <div
        style={{
          height: 500,
          width: "79%",
          textAlign: "center",
          paddingLeft: "215px",
        }}
      >
        <div>
          <div className="home-display">
            {listOfMembers.slice(0, 16).map((info) => {
              const { id, playerName, plotNo, tshirt, bidPrice } = info;
              return (
                <div
                  key={id}
                  className="card"
                  style={{
                    backgroundColor: "firebrick",
                    color: "honeydew",
                    divStyling,
                  }}
                >
                  <h2>{playerName}</h2>
                  <p>{plotNo}</p>
                  <p>{bidPrice}</p>
                </div>
              );
            })}
          </div>
        </div>
      </div>
      <div> </div>
    </div>
  );
};

export default TeamList;
