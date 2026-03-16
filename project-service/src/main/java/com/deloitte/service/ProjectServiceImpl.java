package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.deloitte.exception.AppException;

import com.deloitte.dto.Issue;
import com.deloitte.entity.Project;
import com.deloitte.feigns.IssueFeign;
import com.deloitte.repository.ProjectRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class ProjectServiceImpl implements ProjectService {
	
	  @Autowired
	    private ProjectRepository projectRepository;
	  
	  @Autowired
	  private IssueFeign issueFeign;
	  
	  private static final Logger logger = LoggerFactory.getLogger(ProjectServiceImpl.class);


	@Override
	public List<Project> getAllProjects() {
        logger.info("Fetching all projects");
        List<Project> projects= projectRepository.findAll();
        logger.info("Retrieved {} projects", projects.size());
        return projects;

	}

	@Override
	public Project createProject(Project project) {
		 // Check if project name already exists
        logger.info("Creating new project: {}", project.getProjectName());	
        if (projectRepository.existsByProjectName(project.getProjectName())) {
        throw new AppException("Project with name " + project.getProjectName() + " already exists", 409);
        }
        return projectRepository.save(project);
	}
	

	@Override
	public Project getProjectById(Integer projectId) {
        logger.info("Fetching project by ID: {}", projectId);
		return projectRepository.findById(projectId).orElse(null);
	}

	  @Override
	    public Project updateProject(Integer projectId, Project project) {
	        logger.info("Updating project ID: {}", projectId);
	        Project existingProject = projectRepository.findById(projectId).orElse(null);
	        if (existingProject == null) {
	            throw new RuntimeException("Project not found with ID: " + projectId);
	        }
	        
	        // Check if new project name conflicts with another project
	        if (!existingProject.getProjectName().equals(project.getProjectName()) &&
	            projectRepository.existsByProjectName(project.getProjectName())) {
	            throw new RuntimeException("Project with name " + project.getProjectName() + " already exists");
	        }
	        
	        existingProject.setProjectName(project.getProjectName());
	        existingProject.setProjectOwner(project.getProjectOwner());
	        existingProject.setStartDate(project.getStartDate());
	        existingProject.setEndDate(project.getEndDate());
	        
	        return projectRepository.save(existingProject);
	    }

	        
		
	    @Override
	    public void deleteProject(Integer projectId) {
	        if (!projectRepository.existsById(projectId)) {
	        	throw new AppException("Project not found with id: " + projectId, 404);
	        }
	        projectRepository.deleteById(projectId);
	    }
	

        @Override
        public List<Project> getProjectsByOwner(Integer ownerId) {
        	List<Project> projects = projectRepository.findByProjectOwner(ownerId);
        	if (projects.isEmpty()) {
                logger.warn("No projects found for owner ID: {}", ownerId);
        		throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "No projects found for ownerId: " + ownerId
        );
    }
        return projects;
}


		
		@Override
		public List<Issue> getIssuesByProjectId(Integer projectId) {
			        projectRepository.findById(projectId)
			        .orElseThrow(() -> new RuntimeException("Project not found with the Project id"));

			return issueFeign.getIssuesByProjectId(projectId);
		}



}
