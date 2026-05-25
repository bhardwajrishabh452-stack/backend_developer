
package com.example.demo.entity;
import jakarta.persistence.*;
import java.time.*;

@Entity
public class OvertimeEntry {
  @Id @GeneratedValue
  private Long id;
  @ManyToOne
  private Worker worker;
  private double hours;
  private double amount;
  private String status;
  private LocalDate date;

  public void setWorker(Worker w){this.worker=w;}
  public void setHours(double h){this.hours=h;}
  public void setAmount(double a){this.amount=a;}
  public void setStatus(String s){this.status=s;}
  public void setDate(LocalDate d){this.date=d;}
}
