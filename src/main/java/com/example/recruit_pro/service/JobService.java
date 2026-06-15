package com.example.recruit_pro.service;

import com.example.recruit_pro.dto.JobCreateDTO;
import com.example.recruit_pro.entity.Company;
import com.example.recruit_pro.entity.Job;
import com.example.recruit_pro.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    @Transactional
    public Job createJob(JobCreateDTO dto) {
        Company company = Company.builder()
                .name(dto.getCompany().getName())
                .taxCode(dto.getCompany().getTaxCode())
                .build();

        Job job = Job.builder()
                .title(dto.getTitle())
                .company(company)
                .build();

        return jobRepository.save(job);
    }
}
