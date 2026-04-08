import React from "react";
import { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "react-data-grid/lib/styles.css";
import { DataGrid, GridRowsProp, GridColDef } from "@mui/x-data-grid";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";

const AuctionMember = () => {
  const navigate = useNavigate();
  const [memberName, setMemberName] = useState("");
  const [memberSkill, setMemberSkill] = useState("");
  const [memberPhoto, setMemberPhoto] = useState(null);
  const [tshirt, setTshirt] = useState("");
  const [plotNo, setPlotNo] = useState("");
  const [error, setError] = useState("");
  const [listOfMembers, setListOfMembers] = useState([]);
  const onFileUpload = () => {
    if (memberName === "") {
      setError("Enter Member Name");
    } else if (memberSkill === "") {
      setError("Enter Member Skill");
    } else if (memberPhoto == null) {
      setError("Upload Member Photo");
    } else if (tshirt == "") {
      setError("Enter T-Shirt Size");
    } else if (plotNo == "") {
      setError("Enter Plot No");
    } else {
      setError("");
      apiCall();
    }
  };

  const apiCall = async () => {
    try {
      // const imageBlob = memberPhoto.blob();
      const imageObjectURL = URL.createObjectURL(memberPhoto);
      const form = new FormData();
      form.append("memberPhoto", memberPhoto);
      form.append("memberName", memberName);
      form.append("memberSkill", memberSkill);
      form.append("tshirt", tshirt);
      form.append("plotNo", plotNo);
      form.append("imgUrl", imageObjectURL);
      const customConfig = {
        headers: {
          "Content-Type": "multipart/form-data",
        },
      };

      const response = await axios.post(
        // "http://localhost:9090/AuctionApp/addMember",
        "http://localhost:9091/AuctionApp/addMember",
        form,
        customConfig
      );
      console.log(response.data.status);
      if (response.data.message === "Auction Member Created successfully") {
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
        // "http://localhost:9090/AuctionApp/getListOfMembers",
        "http://localhost:9091/AuctionApp/getListOfMembers",
        customConfig
      );
      setListOfMembers(res.data.data);
      console.log(res.data.data);
    } catch (errors) {
      setError(errors.message);
    }
  };

  useEffect(() => {
    getApiData();
  }, []);

  const columnsNew = [
    { field: "auctionMemberId", headerName: "Member ID", width: 100 },
    { field: "auctionMemberName", headerName: "Member Name", width: 250 },
    { field: "auctionMemberSkill", headerName: "Skill", width: 250 },
    { field: "basePrice", headerName: "Base Price", width: 250 },
    { field: "tshirt", headerName: "T-Shirt", width: 250 },
    { field: "plotNo", headerName: "Plot No", width: 250 },
  ];

  const paginationComponentOptions = {
    selectAllRowsItem: true,
    selectAllRowsItemText: "ALL",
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
        Create Auction Member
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
        <h4 style={{ fontFamily: "cursive", color: "firebrick" }}>
          Add Auction Member
        </h4>
        {error !== null && <div style={{ color: "red" }}>{error}</div>}
        <div>
          Member Name :
          <input
            type="text"
            value={memberName}
            onChange={(e) => setMemberName(e.target.value)}
            placeholder="enter member name"
          />
          <br />
          Member Skill:
          <input
            type="text"
            value={memberSkill}
            onChange={(e) => setMemberSkill(e.target.value)}
            placeholder="enter member skill"
          />
          <br />
          T-shirt size:
          <input
            type="text"
            value={tshirt}
            onChange={(e) => setTshirt(e.target.value)}
            placeholder="enter t-shirt size"
          />
          <br />
          Plot No.:
          <input
            type="text"
            value={plotNo}
            onChange={(e) => setPlotNo(e.target.value)}
            placeholder="enter plot no"
          />
          <br />
          Member Photo:
          <input
            type="file"
            onChange={(e) => setMemberPhoto(e.target.files[0])}
          />
          <br />
          <button onClick={onFileUpload}>Upload!</button>
          <br />
        </div>
      </div>
      <div>
        <h4 style={{ fontFamily: "cursive", color: "firebrick" }}>
          List Of Auction Member
        </h4>

        <div
          style={{
            height: 350,
            width: "80%",
            textAlign: "center",
            paddingLeft: "165px",
          }}
        >
          {/* <DataGrid columns={columns} rows={listOfMembers} allowPaging={true} /> */}
          <DataGrid
            columns={columnsNew}
            rows={listOfMembers}
            getRowId={(row) => row.auctionMemberId}
            style={{ backgroundColor: "firebrick", color: "honeydew" }}
          />
        </div>
      </div>
    </div>
  );
};

export default AuctionMember;
