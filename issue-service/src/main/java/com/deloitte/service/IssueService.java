package com.deloitte.service;

import java.util.List;
import com.deloitte.entity.Issue;

public interface IssueService {
    
    List<Issue> getAllIssues();
    
    Issue createIssue(Issue issue);
    
    Issue getIssueById(Integer issueId);
    
    Issue updateIssue(Integer issueId, Issue issue);
    
    List<Issue> getIssuesByProjectId(Integer projectId);
    
   List<Issue> getIssuesByOwnerId(Integer createdBy);  
    
   
    List<Issue> getIssuesByAssigneeId(Integer assigneeId);


}

