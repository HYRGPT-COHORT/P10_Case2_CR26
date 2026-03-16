package com.deloitte.service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.AppException;
import com.deloitte.repository.IssueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;
    
    private static final Logger logger = LoggerFactory.getLogger(IssueServiceImpl.class);


    @Override
    public List<Issue> getAllIssues() {
        logger.info("Fetching all issues");
        List<Issue> issues=  issueRepository.findAll();
        logger.info("Retrieved {} issues", issues.size());
        return issues;

    }

    @Override
    public Issue createIssue(Issue issue) {
        logger.info("Creating new issue: {} for project ID: {}", issue.getSummary(), issue.getProjectId());
        // Set created_on and last_updated_on to current date
        Date currentDate = new Date(System.currentTimeMillis());
        issue.setCreatedOn(currentDate);
        issue.setLastUpdatedOn(currentDate);
        
        Issue savedIssue = issueRepository.save(issue);
        logger.info("Issue created successfully with ID: {} - {}", savedIssue.getIssueId(), savedIssue.getSummary());
        return savedIssue;
    }
    

    @Override
    public Issue getIssueById(Integer issueId) {
        logger.info("Fetching issue by ID: {}", issueId);
        return issueRepository.findById(issueId)
       .orElseThrow(() -> new AppException("Issue not found with id: " + issueId, 404));
    }

    @Override
    public Issue updateIssue(Integer issueId, Issue issue) {
        logger.info("Updating issue ID: {}", issueId);
        Issue existingIssue = issueRepository.findById(issueId).orElseThrow(() -> {
            logger.error("Cannot update - Issue not found with ID: {}", issueId);
            return new AppException("Issue not found with id: " + issueId, 404);  
        });
        

        if (existingIssue == null) {
            throw new RuntimeException("Issue not found with ID: " + issueId);
        }
        // Update fields
        existingIssue.setAssigneeId(issue.getAssigneeId());
        existingIssue.setDescription(issue.getDescription());
        existingIssue.setPriority(issue.getPriority());
        existingIssue.setProjectId(issue.getProjectId());
        existingIssue.setSprint(issue.getSprint());
        existingIssue.setStatus(issue.getStatus());
        existingIssue.setStoryPoints(issue.getStoryPoints());
        existingIssue.setSummary(issue.getSummary());
        existingIssue.setTags(issue.getTags());
        existingIssue.setType(issue.getType());
        
        return issueRepository.save(existingIssue);
    }
    
    
    @Override
    public List<Issue> getIssuesByProjectId(Integer projectId) {
        logger.info("Fetching issues for project ID: {}", projectId);

     issueRepository.findByProjectId(projectId);

        return issueRepository.findByProjectId(projectId);
    }
    

    @Override
    public List<Issue> getIssuesByOwnerId(Integer createdBy) {
        logger.info("Fetching issues created by user ID: {}", createdBy);
              return issueRepository.findByCreatedBy(createdBy);

            }

    @Override
    public List<Issue> getIssuesByAssigneeId(Integer assigneeId) {
        logger.info("Fetching issues assigned to user ID: {}", assigneeId);
        return issueRepository.findByAssigneeId(assigneeId);
    }
}


    
