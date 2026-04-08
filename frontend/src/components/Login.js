import React from "react";
import { useState } from "react";
// import siteLogo from "../images/AuctionImgCricketNew.jpg";
import siteLogo from "../images/InterGorai2026.jpeg";
// import siteLogo from "../images/InterGorai.jpg";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "../App.css";

const Login = () => {
  const navigate = useNavigate();
  const [username, setUsename] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [postLogin, setPostLogin] = useState("");

  const onLoginClick = (e) => {
    if (username !== "" && password !== "") {
      checkLogin();
    } else {
      setError("Please enter Username/Password");
    }
  };

  const checkLogin = async () => {
    setError("");
    try {
      // alert("check login");
      const form = new FormData();
      form.append("username", username);
      form.append("password", password);
      const customConfig = {
        headers: {
          "Content-Type": "application/json",
        },
      };
      const response = await axios.post(
        "http://localhost:8082/auth/authenticate",
        form,
        customConfig,
      );
      console.log(response);
      if (response !== null) {
        if (response.data === "No User Found") {
          setError("Not able to find user with Username/Password");
        } else {
          // alert("Response came");
          console.log(response.data);
          localStorage.setItem("SavedToken", "Bearer " + response.data);
          setError("Login Successful!");
          navigate("/dashboard");
        }
      } else {
        // alert("No Response");
        setError("Not able to find user with Username/Password");
      }
    } catch (error) {
      setError(error);
    }
  };

  const divStyling = {
    boxShadow: "1px 2px 9px #D6E7D9",
    margin: "1em",
    padding: "1em",
    textAlign: "center",
  };
  return (
    <div>
      {/* className="overlay" */}
      <div style={{ position: "relative", backgroundColor: "bisque" }}>
        <div
          style={{
            position: "absolute",
            top: "5px",
            width: "49%",
            left: "25px",
            // height: "700px",
            height: "900px",
          }}
        >
          <img
            src={siteLogo}
            alt="logo"
            style={{ height: "95%", width: "100%" }}
          />
        </div>
        <div
          style={{
            position: "absolute",
            top: "5px",
            width: "49%",
            right: "25px",
            // height: "700px",
            height: "900px",
            // border: "1px solid black",
            display: "grid",
            placeItems: "center",
            backgroundColor: "azure",
          }}
        >
          <div style={divStyling}>
            {error !== null && <div style={{ color: "red" }}>{error}</div>}
            Username:{" "}
            <input
              type="text"
              placeholder="enter username"
              value={username}
              onChange={(e) => {
                setUsename(e.target.value);
              }}
            />
            <br />
            Password:{" "}
            <input
              type="password"
              placeholder="enter username"
              value={password}
              onChange={(e) => {
                setPassword(e.target.value);
              }}
            />
            <br />
            <input type="button" value="LOGIN" onClick={onLoginClick} />
            <br />
          </div>
        </div>
      </div>
    </div>
  );
};

export default Login;
