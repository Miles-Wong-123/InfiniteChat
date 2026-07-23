package io.github.mileswong123.infinitechat.authentication.controller;

import io.github.mileswong123.infinitechat.authentication.common.Result;
import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlRequest;
import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlResponse;
import io.github.mileswong123.infinitechat.authentication.service.CommonService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController
@Slf4j
@RequestMapping("/api/v1/user/common")
public class CommonController {
    @Resource
    private CommonService commonService;

    @GetMapping("/uploadUrl")
    public Result<UploadUrlResponse> getUploadUrl(@Valid UploadUrlRequest request) throws Exception {
        UploadUrlResponse response = commonService.uploadUrl(request);

        return Result.OK(response);
    }
}
