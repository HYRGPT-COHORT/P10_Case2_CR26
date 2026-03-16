package com.deloitte.dto;


import java.sql.Date;


public class Issue {
  
    private Integer issueId;
    
    private Integer assigneeId;
    
    private Integer createdBy;
    
    private Date createdOn;
    
    private String description;
    
    private Date lastUpdatedOn; 
    
    private String priority;
    
   
    private Integer projectId;
    
   
    private String sprint;
    
   
    private String status;
    
  
    private Integer storyPoints;
    
   
    private String summary;
    
    private String tags;
    
    
    private String type;


	public Integer getIssueId() {
		return issueId;
	}


	public void setIssueId(Integer issueId) {
		this.issueId = issueId;
	}


	public Integer getAssigneeId() {
		return assigneeId;
	}


	public void setAssigneeId(Integer assigneeId) {
		this.assigneeId = assigneeId;
	}


	public Integer getCreatedBy() {
		return createdBy;
	}


	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}


	public Date getCreatedOn() {
		return createdOn;
	}


	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}


	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}


	public String getPriority() {
		return priority;
	}


	public void setPriority(String priority) {
		this.priority = priority;
	}


	public Integer getProjectId() {
		return projectId;
	}


	public void setProjectId(Integer projectId) {
		this.projectId = projectId;
	}


	public String getSprint() {
		return sprint;
	}


	public void setSprint(String sprint) {
		this.sprint = sprint;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Integer getStoryPoints() {
		return storyPoints;
	}


	public void setStoryPoints(Integer storyPoints) {
		this.storyPoints = storyPoints;
	}


	public String getSummary() {
		return summary;
	}


	public void setSummary(String summary) {
		this.summary = summary;
	}


	public String getTags() {
		return tags;
	}


	public void setTags(String tags) {
		this.tags = tags;
	}


	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}
    
    

}

