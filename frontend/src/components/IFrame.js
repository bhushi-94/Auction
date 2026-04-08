import React from "react";

function IFrame({ imgpath }) {
  return (
    <div>
      <img src={imgpath} height="100%" width="100%" alt="player_photo" />
    </div>
  );
}

export default IFrame;
