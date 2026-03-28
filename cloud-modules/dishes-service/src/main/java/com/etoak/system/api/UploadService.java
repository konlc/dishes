package com.etoak.system.api;

import com.etoak.common.core.vo.ResultVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient("upload-service")
public interface UploadService {

    /**
     * key=value
     * 基本数据类型 String  => @RequestParam
     * JavaBean => @SpringQueryMap
     * 特殊 key=value
     * 1. MultipartFile => @RequestPart
     * 2. 请求参数类型 Http => multipart/form-data
     *  consumes => 请求
     *  produces => 响应
     */
    @PostMapping(value = "upload/image",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResultVO<String> uploadImage(@RequestPart MultipartFile file);
}
