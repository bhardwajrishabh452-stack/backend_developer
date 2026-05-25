
package com.example.demo.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Worker;
public interface WorkerRepo extends JpaRepository<Worker,Long>{}
