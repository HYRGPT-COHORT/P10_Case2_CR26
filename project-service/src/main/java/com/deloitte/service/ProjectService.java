package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	
	   List<Project> getAllProjects();
	    
	    Project createProject(Project project);
	    
	    Project getProjectById(Integer projectId);
	    
	    Project updateProject(Integer projectId, Project project);
	    
	    void deleteProject(Integer projectId);
	    
	    List<Project> getProjectsByOwner(Integer ownerId);
	    
	    //Interservice communication
	    List<Issue> getIssuesByProjectId(Integer projectId);
}
