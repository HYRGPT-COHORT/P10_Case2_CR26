package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

@RestController
@RequestMapping("/api/issues")
public class IssueController {
    
    @Autowired
    private IssueService issueService;
        
    /**
     * Retrieves all issues in the system.
     * 
     * @return ResponseEntity containing a list of all issues with HTTP status 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        List<Issue> issues = issueService.getAllIssues();
        return ResponseEntity.ok(issues);
    }
    
    /**
     * Creates a new issue.
     * 
     * @param issue the issue object to be created (from request body)
     * @return ResponseEntity with success message and issue ID if created (HTTP 201),
     *         or error message if creation fails (HTTP 400)
     */
    @PostMapping
    public ResponseEntity<String> createIssue(@RequestBody Issue issue) {
        try {
            Issue createdIssue = issueService.createIssue(issue);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Issue created successfully. Issue ID: " + createdIssue.getIssueId());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
    /**
     * Retrieves a specific issue by its ID.
     * 
     * @param id the unique identifier of the issue
     * @return ResponseEntity containing the issue if found (HTTP 200),
     *         or HTTP 404 (Not Found) if issue doesn't exist
     */
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(@PathVariable Integer id) {
        Issue issue = issueService.getIssueById(id);
        if (issue != null) {
            return ResponseEntity.ok(issue);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Updates an existing issue.
     * 
     * @param id the unique identifier of the issue to update
     * @param issue the issue object containing updated information
     * @return ResponseEntity with success message and issue ID if updated (HTTP 200),
     *         or error message if update fails (HTTP 400)
     */
    @PutMapping("/{id}")
    public ResponseEntity<String> updateIssue(@PathVariable Integer id, @RequestBody Issue issue) {
        try {
            Issue updatedIssue = issueService.updateIssue(id, issue);
            return ResponseEntity.ok("Issue updated successfully. Issue ID: " + updatedIssue.getIssueId());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
    /**
     * Retrieves all issues associated with a specific project.
     * 
     * @param projectId the unique identifier of the project
     * @return ResponseEntity containing a list of issues for the specified project (HTTP 200)
     */    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable Integer projectId) {
        List<Issue> issues = issueService.getIssuesByProjectId(projectId);
        return ResponseEntity.ok(issues);
    }
    
     /**
      * Retrieves all issues created by a specific user.
      * 
      * @param createdBy the unique identifier of the user who created the issues
      * @return ResponseEntity containing a list of issues created by the specified user (HTTP 200)
      */    
     @GetMapping("/owner/{createdBy}")
    public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable Integer createdBy) {
            List<Issue> issues = issueService.getIssuesByOwnerId(createdBy);
            return ResponseEntity.ok(issues);
        }
    
    
      /**
       * Retrieves all issues assigned to a specific user.
       * 
       * @param assigneeId the unique identifier of the user to whom issues are assigned
       * @return ResponseEntity containing a list of issues assigned to the specified user (HTTP 200)
       */
     @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable Integer assigneeId) {
        List<Issue> issues = issueService.getIssuesByAssigneeId(assigneeId);
        return ResponseEntity.ok(issues);
    }
}



    
    


