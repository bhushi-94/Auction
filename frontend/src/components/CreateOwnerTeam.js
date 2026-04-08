import React from "react";
import ReactDataGrid from "react-data-grid";
import "react-data-grid/lib/styles.css";
import { useState, useEffect } from "react";
import axios from "axios";
import { DataGrid, GridRowsProp, GridColDef } from "@mui/x-data-grid";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";

const CreateOwnerTeam = () => {
  const [ownerName, setOwnerName] = useState("");
  const [ownerGender, setOwnerGender] = useState("");
  const [teamName, setTeamName] = useState("");
  const [teamLogo, setTeamLogo] = useState(null);
  const [error, setError] = useState("");
  const [listOfMembers, setListOfMembers] = useState([]);

  const onFileUpload = () => {
    // alert("Button Clicked");
    if (ownerName === "") {
      setError("Enter Owner Name");
    } else if (ownerGender === "") {
      setError("Enter Owner Gender");
    } else if (teamName === "") {
      setError("Enter Team Name");
    } else if (teamLogo == null) {
      setError("Upload Team Logo");
    } else {
      setError("");
      apiCall();
    }
  };

  const apiCall = async () => {
    try {
      console.log(ownerName + "---" + teamName + "---" + teamLogo);
      const form = new FormData();
      form.append("ownerName", ownerName);
      form.append("ownerGender", ownerGender);
      form.append("teamName", teamName);
      form.append("teamLogo", teamLogo);
      const customConfig = {
        headers: {
          "Content-Type": "multipart/form-data",
        },
      };

      const response = await axios.post(
        // "http://localhost:9090/AuctionApp/addOwnerTeam",
        "http://localhost:9091/AuctionApp/addOwnerTeam",
        form,
        customConfig
      );
      console.log(response.data);
      console.log(response.data.status);
      if (
        response.data.message ===
        "Owner and Team Created, Owner assigned the Team"
      ) {
        window.location.reload();
      } else {
        setError(
          "Something went wrong while adding member. Please contact System Administrator"
        );
      }
    } catch (error) {
      setError(error);
    }
  };

  const getApiData = async () => {
    try {
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };
      const res = await axios.get(
        "http://localhost:9091/AuctionApp/getListOfOwnerTeam",
        customConfig
      );
      setListOfMembers(res.data.data);
      console.log(res.data.data);
    } catch (errors) {
      setError(errors.message);
    }
  };

  const columnsNew = [
    { field: "ownerId", headerName: "ID", width: 50 },
    { field: "ownerName", headerName: "Owner Name", width: 200 },
    { field: "ownerGender", headerName: "Gender", width: 200 },
    { field: "virtualMoney", headerName: "Auction Money", width: 200 },
    { field: "teamName", headerName: "Team Name", width: 200 },
  ];

  useEffect(() => {
    getApiData();
  }, []);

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
        Create Owner and Team
      </h1>
      <div
        id="AuctionSetUp"
        style={{
          left: "10px",
          right: "10px",
          top: "5px",
          border: "1px solid black",
          borderRadius: "16px",
        }}
      >
        Add Owner and Team
        {error !== null && <div style={{ color: "red" }}>{error}</div>}
        <div>
          Owner Name :
          <input
            type="text"
            value={ownerName}
            onChange={(e) => setOwnerName(e.target.value)}
            placeholder="enter owner name"
          />
          <br />
          Owner Gender:
          <input
            type="text"
            value={ownerGender}
            onChange={(e) => setOwnerGender(e.target.value)}
            placeholder="enter owner gender"
          />
          <br />
          Team Name:
          <input
            type="text"
            value={teamName}
            onChange={(e) => setTeamName(e.target.value)}
            placeholder="enter team name"
          />
          <br />
          Team Logo:
          <input type="file" onChange={(e) => setTeamLogo(e.target.files[0])} />
          <br />
          <button onClick={onFileUpload}>Upload!</button>
          <br />
        </div>
      </div>
      <div
        style={{
          height: 350,
          width: "56%",
          textAlign: "center",
          paddingLeft: "360px",
        }}
      >
        <h4 style={{ fontFamily: "cursive", color: "firebrick" }}>
          List Of Owners With Team
        </h4>
        {/* <DataGrid columns={columns} rows={listOfMembers} allowPaging={true} /> */}
        <DataGrid
          columns={columnsNew}
          rows={listOfMembers}
          getRowId={(row) => row.ownerId}
          style={{ backgroundColor: "firebrick", color: "honeydew" }}
        />
      </div>
    </div>
  );
};

export default CreateOwnerTeam;
