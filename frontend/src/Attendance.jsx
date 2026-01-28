import React, {useEffect, useState} from "react";
import axios from "axios";

export default function Attendance({token, onLogout}){
  const [sessions, setSessions] = useState([]);
  const [attendance, setAttendance] = useState([]);

  useEffect(()=>{
    axios.get("http://localhost:8080/api/sessions", { headers:{ Authorization: "Bearer "+token } }).then(r=>setSessions(r.data)).catch(()=>{});
    axios.get("http://localhost:8080/api/attendance", { headers:{ Authorization: "Bearer "+token } }).then(r=>setAttendance(r.data)).catch(()=>{});
  }, [token]);

  async function mark(sessionId){
    // demo: mark attendance for userId=1
    await axios.post(`http://localhost:8080/api/sessions/${sessionId}/attendance`, { userId: 1, present: true }, { headers:{ Authorization: "Bearer "+token } });
    const r = await axios.get("http://localhost:8080/api/attendance", { headers:{ Authorization: "Bearer "+token } });
    setAttendance(r.data);
  }

  return (
    <div>
      <button onClick={onLogout}>Logout</button>
      <h3>Sessions</h3>
      <ul>{sessions.map(s=> <li key={s.id}>{s.course?.title || "Course"} - {s.startedAt} <button onClick={()=>mark(s.id)}>Mark Attendance (demo userId=1)</button></li>)}</ul>
      <h3>Attendance records</h3>
      <ul>{attendance.map(a=> <li key={a.id}>session:{a.session?.id} student:{a.student?.username} present:{a.present} at:{a.recordedAt}</li>)}</ul>
    </div>
  );
}
