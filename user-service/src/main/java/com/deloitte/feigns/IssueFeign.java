package com.deloitte.feigns;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;


@FeignClient(name = "ISSUE-SERVICE" ,path="/api/issues")
public interface IssueFeign {

	  @GetMapping("/assignee/{assigneeId}")
	  public List<Issue> getIssuesByAssigneeId(@PathVariable Integer assigneeId);
}
