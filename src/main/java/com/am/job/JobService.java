package com.am.job;

import com.am.job.dto.JobDTO;

import java.util.List;

public interface JobService {

   List<JobDTO> findAll();
   void createJob(Job job);
   JobDTO getJobById(Long id);
   boolean deleteJobbyId(Long id);
   boolean updateJobById(Long id, Job updatedJob);
}
