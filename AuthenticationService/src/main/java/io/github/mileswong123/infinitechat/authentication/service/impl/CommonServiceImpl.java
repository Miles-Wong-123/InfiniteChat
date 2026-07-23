package io.github.mileswong123.infinitechat.authentication.service.impl;

import io.github.mileswong123.infinitechat.authentication.constants.config.OSSConstant;
import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlRequest;
import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlResponse;
import io.github.mileswong123.infinitechat.authentication.service.CommonService;
import io.github.mileswong123.infinitechat.authentication.utils.OSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CommonServiceImpl implements CommonService {
    @Autowired
    private OSSUtils ossUtils;

    @Override
    public UploadUrlResponse uploadUrl(UploadUrlRequest request) throws Exception {
        String fileName = request.getFileName();

        String uploadUrl = ossUtils.uploadUrl(OSSConstant.BUCKET_NAME, fileName, OSSConstant.PICTURE_EXPIRE_TIME);
        String downUrl = ossUtils.downUrl(OSSConstant.BUCKET_NAME, fileName);

        UploadUrlResponse response = new UploadUrlResponse();
        response.setUploadUrl(uploadUrl)
                .setDownloadUrl(downUrl);

        return response;
    }
}
