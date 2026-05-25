package com.example.demo.service;

import com.example.demo.dto.ClockInRequest;
import com.example.demo.dto.ClockOutRequest;
import com.example.demo.entity.Attendance;
import com.example.demo.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public String clockIn(ClockInRequest request) {

        Attendance attendance = new Attendance();

        attendance.setWorkerId(request.getWorkerId());
        attendance.setSiteId(request.getSiteId());
        attendance.setClockIn(LocalDateTime.now());

        attendanceRepository.save(attendance);

        return "Clock In Success";
    }

    public String clockOut(ClockOutRequest request) {

        Attendance attendance = attendanceRepository
                .findByWorkerIdAndClockOutIsNull(request.getWorkerId())
                .orElseThrow(() -> new RuntimeException("Attendance not found"));

        attendance.setClockOut(LocalDateTime.now());

        double hours = Duration.between(
                attendance.getClockIn(),
                attendance.getClockOut()
        ).toHours();

        attendance.setTotalHours(hours);

        attendanceRepository.save(attendance);

        return "Clock Out Success";
    }
}