import React, { useState } from "react";
import Login from "./Login";
import Attendance from "./Attendance";

export default function App(){
  const [token, setToken] = useState(localStorage.getItem("token"));
  return (
    <div style={{padding:20}}>
      <h1>Attendance Management — Frontend</h1>
      {!token ? <Login onLogin={(t)=>{setToken(t); localStorage.setItem("token", t);}} /> : <Attendance token={token} onLogout={()=>{localStorage.removeItem("token"); setToken(null);}} />}
    </div>
  );
}
