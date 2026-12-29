package com.shubham.testtrack.repository;
import com.shubham.testtrack.model.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BugRepository extends JpaRepository<Bug, Long> {}
