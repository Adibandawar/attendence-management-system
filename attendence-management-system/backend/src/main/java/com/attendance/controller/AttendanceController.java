package com.attendance.controller;

import com.attendance.entity.Attendance;
import com.attendance.entity.Session;
import com.attendance.entity.User;
import com.attendance.repository.AttendanceRepository;
import com.attendance.repository.SessionRepository;
import com.attendance.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;
    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;

    public AttendanceController(AttendanceRepository attendanceRepository, SessionRepository sessionRepository, UserRepository userRepository) {
        this.attendanceRepository = attendanceRepository;
        this.sessionRepository = sessionRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/sessions")
    public List<Session> listSessions() { return sessionRepository.findAll(); }

    @PostMapping("/sessions/{sessionId}/attendance")
    public ResponseEntity<?> markAttendance(@PathVariable Long sessionId, @RequestBody Map<String,Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        boolean present = Boolean.parseBoolean(body.getOrDefault("present", true).toString());
        Session session = sessionRepository.findById(sessionId).orElseThrow();
        User student = userRepository.findById(userId).orElseThrow();
        Attendance a = new Attendance();
        a.setSession(session);
        a.setStudent(student);
        a.setPresent(present);
        a.setRecordedAt(LocalDateTime.now());
        attendanceRepository.save(a);
        return ResponseEntity.ok(Map.of("id", a.getId()));
    }

    @GetMapping("/attendance")
    public List<Attendance> listAll() { return attendanceRepository.findAll(); }
}
