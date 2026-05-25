
package com.example.demo.repo;
import org.springframework.data.jpa.repository.*;
import java.util.*;
import com.example.demo.entity.AttendanceLog;

public interface AttendanceRepo extends JpaRepository<AttendanceLog,Long>{
 @Query("SELECT a FROM AttendanceLog a WHERE a.worker.id=:id AND a.clockOut IS NULL")
 Optional<AttendanceLog> findActive(Long id);
}
