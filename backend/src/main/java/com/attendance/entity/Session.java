package com.attendance.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
public class Session {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "course_id")
  private Course course;

  private LocalDateTime startedAt;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public Course getCourse(){ return course; }
  public void setCourse(Course course){ this.course = course; }
  public LocalDateTime getStartedAt(){ return startedAt; }
  public void setStartedAt(LocalDateTime startedAt){ this.startedAt = startedAt; }
}
