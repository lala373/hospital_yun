package com.neuedu.service.check;

import com.neuedu.bean.RestBean;

public interface CheckApplyService {
    RestBean getWaitCheck(String caseNumber, String realName, int page, int size);

    int getWaitCheckCount();

    int getFinishCheckCount();
}
