import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import jwt_decode from "jwt-decode";
import rightlogo from "../images/Navdeep_logo.png";
import leftlogo from "../images/Navdeep_symbol_2.png";

const Dashboard = () => {
  const navigate = useNavigate();
  const [requestParam, setRequestParam] = useState("");
  const [role, setRole] = useState("");
  const auctionSetup = (e) => {
    navigate("/auctionSetup");
  };
  const startAuction = (e) => {
    navigate("/startAuction");
  };
  const teamList = (e) => {
    navigate("/teamList");
  };

  const divStyling = {
    boxShadow: "1px 2px 9px #D6E7D9",
    margin: "1em",
    padding: "1em",
    textAlign: "center",
  };

  const getRoles = () => {
    const token = localStorage.getItem("SavedToken");
    const decoded = jwt_decode(token);
    setRole(decoded.role);
    console.log(decoded);
    // alert("Dashboard==" + decoded.role);
  };

  useEffect(() => {
    getRoles();
  }, []);

  return (
    <div>
      {/* className="overlay" */}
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
      <h1 style={{ fontFamily: "cursive", color: "firebrick" }}>Auction App</h1>
      <div style={{ position: "relative" }}>
        {role === "ADMIN" && (
          <div
            id="AuctionSetUp"
            style={{
              position: "absolute",
              top: "25px",
              width: "30%",
              left: "25px",
              height: "500px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              backgroundColor: "firebrick",
              color: "cyan",
            }}
            onClick={auctionSetup}
          >
            <div style={divStyling}>
              Auction Setup
              {/* <img src={setup} alt={"setup"} /> */}
            </div>
          </div>
        )}

        <div
          id="StartAuction"
          style={{
            position: "absolute",
            top: "25px",
            width: "30%",
            left: "530px",
            height: "500px",
            border: "1px solid black",
            display: "grid",
            placeItems: "center",
            borderRadius: "16px",
            backgroundColor: "firebrick",
            color: "cyan",
          }}
          onClick={startAuction}
        >
          <div style={divStyling}>Start Auction</div>
        </div>

        {(role === "ADMIN" || role === "OWNER") && (
          <div
            id="TeamList"
            style={{
              position: "absolute",
              top: "25px",
              width: "30%",
              left: "1035px",
              height: "500px",
              border: "1px solid black",
              display: "grid",
              placeItems: "center",
              borderRadius: "16px",
              backgroundColor: "firebrick",
              color: "cyan",
            }}
            onClick={teamList}
          >
            <div style={divStyling}>Team List</div>
          </div>
        )}
      </div>
    </div>
  );
};

export default Dashboard;
