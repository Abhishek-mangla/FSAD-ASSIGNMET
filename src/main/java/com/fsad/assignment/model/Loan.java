package com.fsad.assignment.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
@Data
@Entity
@Table(name="loans")
public class Loan {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  @ManyToOne @JoinColumn(name="equipment_id")
  private Equipment equipment;
  @ManyToOne @JoinColumn(name="user_id")
  private User user;
  private LocalDate startDate;
  private LocalDate dueDate;
  private boolean returned=false;
  private boolean overdue=false;
}