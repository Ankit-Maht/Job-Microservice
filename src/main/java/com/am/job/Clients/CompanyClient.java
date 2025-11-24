package com.am.job.Clients;

import com.am.job.external.Company;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COMPANY-MICROSERVICE",
        url = "${company-microservice.url}")
public interface CompanyClient {

    @GetMapping("companies/{id}")
    Company getCompany(@PathVariable("id") Long id);
}
