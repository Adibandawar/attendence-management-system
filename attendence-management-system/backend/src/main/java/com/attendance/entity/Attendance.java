package com.attendance.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_records")
public class Attendance {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  private Session session;

  @ManyToOne
  private User student;

  private boolean present;

  private LocalDateTime recordedAt;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public Session getSession(){ return session; }
  public void setSession(Session session){ this.session = session; }
  public User getStudent(){ return student; }
  public void setStudent(User student){ this.student = student; }
  public boolean isPresent(){ return present; }
  public void setPresent(boolean present){ this.present = present; }
  public LocalDateTime getRecordedAt(){ return recordedAt; }
  public void setRecordedAt(LocalDateTime recordedAt){ this.recordedAt = recordedAt; }
}
