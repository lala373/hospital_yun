package com.neuedu.service.check.impl;

import com.neuedu.bean.RestBean;
import com.neuedu.mapper.CheckRequestMapper;
import com.neuedu.service.check.CheckApplyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CheckApplyServiceImpl implements CheckApplyService {
    private final CheckRequestMapper mapper;

    public CheckApplyServiceImpl(CheckRequestMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public RestBean getWaitCheck(String caseNumber, String realName, int page, int size) {
        return new RestBean(
                mapper.getWaitCheck(caseNumber, realName, page, size),
                mapper.getWaitCheckCount(caseNumber, realName),
                "查询成功", "success"
        );
    }

    @Override
    public int getWaitCheckCount() {
        return mapper.getWaitCheckCount("", "");
    }

    @Override
    public int getFinishCheckCount() {
        return mapper.getFinishCheckCount();
    }
}
