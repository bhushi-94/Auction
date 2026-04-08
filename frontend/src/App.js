import logo from "./logo.svg";
import "./App.css";
import LOGIN from "./components/Login";
import { Routes, Route } from "react-router-dom";
import Dashboard from "./components/Dashboard";
import AuctionSetup from "./components/AuctionSetup";
import StartAuctionCricket from "./components/StartAuctionEkta";
import StartAuctionCricketEkta from "./components/StartAuctionEkta";
import StartAuctionCricketKhade from "./components/StartAuctionCricketKhade";
import AuctionMember from "./components/AutionMember";
import CreateOwnerTeam from "./components/CreateOwnerTeam";
import TeamList from "./components/TeamList";
import StartAuctionInterGorai from "./components/StartAuctionInterGorai";
import StartAuctionVolleyball from "./components/StartAuctionVolleyball";
import { useState, useEffect } from "react";
import Background from "../src/images/Navdeep_symbol_2.png";
import IFrame from "./components/IFrame";

function App() {
  return (
    <div
      className="App"
      style={{
        backgroundImage: `url(${Background})`,
        backgroundRepeat: "round",
        height: "900px",
      }}
    >
      <Routes>
        <Route exact path="/" element={<LOGIN />}></Route>
        <Route exact path="/dashboard" element={<Dashboard />}></Route>
        <Route exact path="/auctionSetup" element={<AuctionSetup />}></Route>
        {/* <Route
          exact
          path="/startAuction"
          element={<StartAuctionCricket />}
        ></Route> */}
        <Route
          exact
          path="/startAuction"
          element={<StartAuctionCricketEkta />}
        ></Route>
        {/* <Route
          exact
          path="/startAuction"
          element={<StartAuctionInterGorai />}
        ></Route> */}
        {/* <Route
          exact
          path="/startAuction"
          element={<StartAuctionVolleyball />}
        ></Route> */}
        {/* <Route
          exact
          path="/startAuction"
          element={<StartAuctionCricketKhade />}
        ></Route> */}
        <Route exact path="/createMember" element={<AuctionMember />}></Route>
        <Route exact path="/teamList" element={<TeamList />}></Route>
        <Route
          exact
          path="/createOwnerTeam"
          element={<CreateOwnerTeam />}
        ></Route>
      </Routes>
    </div>
  );
}

export default App;
