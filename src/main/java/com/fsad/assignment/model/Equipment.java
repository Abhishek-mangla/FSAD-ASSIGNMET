package com.fsad.assignment.model;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name="equipment")
public class Equipment {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String category;
  private String conditionStatus;
  private Integer quantity;
}