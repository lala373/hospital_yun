package com.neuedu.controller.check;

import com.neuedu.bean.RestBean;
import com.neuedu.service.check.CheckApplyService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@CrossOrigin(origins = "http://localhost:8080")
public class CheckApplyController {
    private final CheckApplyService service;

    public CheckApplyController(CheckApplyService service) {
        this.service = service;
    }

    // 按挂号记录分页。病历号和姓名都可以留空。
    @GetMapping("/getWaitCheck")
    public RestBean getWaitCheck(
            @RequestParam(value = "case_number", defaultValue = "") String caseNumber,
            @RequestParam(value = "real_name", defaultValue = "") String realName,
            @RequestParam(value = "nowPageNumber", defaultValue = "1") int page,
            @RequestParam(value = "pageSize", defaultValue = "10") int size) {
        if (page < 1 || size < 1 || size > 100 ||
                (long) (page - 1) * size > Integer.MAX_VALUE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "分页参数无效");
        }
        return service.getWaitCheck(caseNumber.trim(), realName.trim(), page, size);
    }

    @GetMapping("/getWaitCheckCount")
    public int getWaitCheckCount() {
        return service.getWaitCheckCount();
    }

    @GetMapping("/getFinishCheckCount")
    public int getFinishCheckCount() {
        return service.getFinishCheckCount();
    }
}
