package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    
    @Autowired
    private ProjectService projectService;
    
    
    /**
     *         Retrieve all projects
     * @return ResponseEntity containing a list of all projects with HTTP status 200 (OK)
     */
    @GetMapping("")
    public ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }
    

    /**
     *         Create new project
     * @param project the project object to be created (from request body)
     * @return ResponseEntity with success message and project ID if created (HTTP 201),
     *         or error message if creation fails (HTTP 400)
     */
    @PostMapping("")
    public ResponseEntity<String> createProject(@RequestBody Project project) {
        try {
            Project createdProject = projectService.createProject(project);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Project created successfully. Project ID: " + createdProject.getId());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
     
    /**
     *         Get project by ID
     * @param projectId the project object to be created (from request body)
     * @return with success message and project ID if created (HTTP 201),
	 *         or error message if creation fails (HTTP 400)
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectById(@PathVariable Integer projectId) {
        Project project = projectService.getProjectById(projectId);
        if (project != null) {
            return ResponseEntity.ok(project);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    
    /**
     *           Update project
     * @param projectId  the unique identifier of the project
     * @param project  the project object containing updated information
     * @return ResponseEntity with success message and project ID if updated (HTTP 200),
     *         or error message if update fails (HTTP 400)	
     */
    @PutMapping("/{projectId}")
    public ResponseEntity<String> updateProject(@PathVariable Integer projectId, @RequestBody Project project) {
        try {
            Project updatedProject = projectService.updateProject(projectId, project);
            return ResponseEntity.ok("Project updated successfully. Project ID: " + updatedProject.getId());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
   
    /**
     *          Delete project
     * @param projectId the unique identifier of the project to delete
     * @return ResponseEntity with success message if deleted (HTTP 200),
     *         or error message if deletion fails (HTTP 400)
     */
    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(@PathVariable Integer projectId) {
        try {
            projectService.deleteProject(projectId);
            return ResponseEntity.ok("Project deleted successfully. Project ID: " + projectId);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
    
    
    /**
     *     Get projects by owner ID
     * @param ownerId the unique identifier of the project owner 
     * @return ResponseEntity containing a list of projects owned by the specified user
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable Integer ownerId) {
        List<Project> projects = projectService.getProjectsByOwner(ownerId);
        return ResponseEntity.ok(projects);
    }
    
    
 
    
    /**
     *  Get issues by project ID (Inter-Service communication)
     * @param projectId 
     * @return ResponseEntity containing a list of issues for the specified project (HTTP 200)
     */
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable Integer projectId) {
    List<Issue> issues = projectService.getIssuesByProjectId(projectId);
    return ResponseEntity.ok(issues);
   

    }
    
}




