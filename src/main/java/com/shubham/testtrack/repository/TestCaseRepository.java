package com.shubham.testtrack.repository;
import com.shubham.testtrack.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {}
