
package com.example.demo.entity;
import jakarta.persistence.*;
import java.time.*;

@Entity
public class AttendanceLog {
  @Id @GeneratedValue
  private Long id;
  @ManyToOne
  private Worker worker;
  private LocalDateTime clockIn;
  private LocalDateTime clockOut;
  private double totalHours;
  private double overtimeHours;

  public Long getId(){return id;}
  public Worker getWorker(){return worker;}
  public void setWorker(Worker w){this.worker=w;}
  public LocalDateTime getClockIn(){return clockIn;}
  public void setClockIn(LocalDateTime t){this.clockIn=t;}
  public LocalDateTime getClockOut(){return clockOut;}
  public void setClockOut(LocalDateTime t){this.clockOut=t;}
  public double getTotalHours(){return totalHours;}
  public void setTotalHours(double h){this.totalHours=h;}
  public double getOvertimeHours(){return overtimeHours;}
  public void setOvertimeHours(double h){this.overtimeHours=h;}
}
