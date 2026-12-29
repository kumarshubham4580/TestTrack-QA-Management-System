package com.shubham.testtrack.controller;

import com.shubham.testtrack.model.Bug;
import com.shubham.testtrack.model.TestCase;
import com.shubham.testtrack.repository.BugRepository;
import com.shubham.testtrack.repository.TestCaseRepository;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final TestCaseRepository tests;
    private final BugRepository bugs;

    public ApiController(TestCaseRepository tests, BugRepository bugs) {
        this.tests = tests; this.bugs = bugs;
    }

    @GetMapping("/health")
    public Map<String,String> health(){ return Map.of("status","UP","application","TestTrack"); }

    @GetMapping("/testcases")
    public java.util.List<TestCase> allTests(){ return tests.findAll(); }

    @PostMapping("/testcases")
    @ResponseStatus(HttpStatus.CREATED)
    public TestCase createTest(@Valid @RequestBody TestCase test){ return tests.save(test); }

    @PatchMapping("/testcases/{id}/status")
    public TestCase updateTestStatus(@PathVariable Long id, @RequestBody Map<String,String> body) {
        TestCase test = tests.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        String status = body.get("status");
        if (!java.util.Set.of("Not Run","Pass","Fail","Blocked").contains(status))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid test status");
        test.setStatus(status);
        return tests.save(test);
    }

    @GetMapping("/bugs")
    public java.util.List<Bug> allBugs(){ return bugs.findAll(); }

    @PostMapping("/bugs")
    @ResponseStatus(HttpStatus.CREATED)
    public Bug createBug(@Valid @RequestBody Bug bug){ return bugs.save(bug); }

    @PatchMapping("/bugs/{id}/status")
    public Bug updateBugStatus(@PathVariable Long id, @RequestBody Map<String,String> body) {
        Bug bug = bugs.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        String status = body.get("status");
        if (!java.util.Set.of("Open","In Progress","Fixed","Retest","Closed","Reopened").contains(status))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid bug status");
        bug.setStatus(status);
        return bugs.save(bug);
    }
}
