package io.github.mileswong123.infinitechat.authentication.service;

import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlRequest;
import io.github.mileswong123.infinitechat.authentication.data.common.uploadUrl.UploadUrlResponse;

public interface CommonService {
    UploadUrlResponse uploadUrl(UploadUrlRequest request) throws Exception;
}
