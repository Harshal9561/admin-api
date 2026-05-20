package com.harshal_it.Admin_API.service;

import com.harshal_it.Admin_API.dto.ReportFilterDto;

public interface ReportService {
    public byte[] generateReport(ReportFilterDto filterDto) throws Exception;

}
