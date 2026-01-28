import React, {useState} from "react";
import axios from "axios";

export default function Login({onLogin}){
  const [username,setUsername]=useState("");
  const [password,setPassword]=useState("");
  const [err,setErr]=useState("");

  async function submit(e){
    e.preventDefault();
    try{
      const res = await axios.post("http://localhost:8080/api/auth/login", { username, password });
      onLogin(res.data.token);
    }catch(err){
      setErr("Login failed");
    }
  }

  return (
    <div>
      <h2>Login</h2>
      <form onSubmit={submit}>
        <div><input placeholder="username" value={username} onChange={e=>setUsername(e.target.value)} /></div>
        <div><input placeholder="password" type="password" value={password} onChange={e=>setPassword(e.target.value)} /></div>
        <button>Login</button>
      </form>
      {err && <div style={{color:"red"}}>{err}</div>}
    </div>
  );
}
