package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.entity.Issue;
import com.deloitte.enums.Priority;
import com.deloitte.enums.Status;

public interface IssueRepository extends JpaRepository<Issue, Integer> {
    
    List<Issue> findByProjectId(Integer projectId);
    
    
    List<Issue> findByStatus(Status status);
    
    List<Issue> findByPriority(Priority priority);
    
    List<Issue> findByCreatedBy(Integer createdBy);
    
    List<Issue> findByAssigneeId(Integer assigneeId);
    


    
    
}

