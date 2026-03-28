package com.etoak.system.controller;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.etoak.common.core.exception.ParamException;
import com.etoak.common.core.properties.ImageProperties;
import com.etoak.common.core.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/upload")
public class UploadController {

    @Autowired
    ImageProperties imageProperties;

    @PostMapping("/image")
    public ResultVO<String> uploadImage(MultipartFile file) {

        // 1. 判空 null || 0字节
        if (ObjectUtil.isEmpty(file) || file.isEmpty()) {
            throw new ParamException("文件不允许为空");
        }
        // 2. 判断类型
        String type = file.getContentType();
        List<String> typeList = imageProperties.getTypeList();
        if (!typeList.contains(type)) {
            String types = typeList.stream().map(x -> x.split("/")[1])
                    .collect(Collectors.joining(";"));

            throw new ParamException("仅允许上传"+types);
        }
        // 3. 创建目录
        String location = imageProperties.getLocations();
        File parent = new File(location);
        if(!parent.exists()){
            parent.mkdirs();
        }
        // 4. 创建文件 .png + uuid
        String originalFilename = file.getOriginalFilename();
        String fileName = IdUtil.simpleUUID() + "."
                + originalFilename.substring(originalFilename.lastIndexOf(".")+1);
        File dest = new File(parent, fileName);
        // 5. 上传
        try {
            file.transferTo(dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
        // 6. 组装返回内容
        String res = imageProperties.getMapping().endsWith("/")?imageProperties.getMapping() + fileName
                : imageProperties.getMapping() + "/" + fileName;

        // 7. 返回
        return ResultVO.success(res);
    }
}
