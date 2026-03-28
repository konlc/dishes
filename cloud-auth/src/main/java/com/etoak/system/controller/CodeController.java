package com.etoak.system.controller;


import cn.hutool.core.codec.Base64Encoder;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.etoak.common.core.common.CommonConstant;
import com.etoak.common.core.vo.ResultVO;
import com.etoak.common.redis.RedisService;
import com.etoak.vo.CodeVO;
import com.google.code.kaptcha.impl.DefaultKaptcha;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.FastByteArrayOutputStream;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/code")
public class CodeController {

    @Autowired
    RedisService redisService;

    @Autowired
    DefaultKaptcha kaptcha;

    @GetMapping("/getCode")
    public ResultVO<CodeVO> getCode() throws IOException {
        // 1. 生成文本信息 1+1=?@2 Kaptcha
        String text = kaptcha.createText();
        // 2. 分开 算式和答案
        //textArray[0] 1+1=?
        //textArray[1] 2
        String[] textArray = text.split(StrUtil.AT);
        // 3. 存储答案
        String uuid =IdUtil.simpleUUID();
        String key = CommonConstant.REDIS_CODE_PREFIX + uuid;
        redisService.set(key, textArray[1],5, TimeUnit.MINUTES);
        // 4. 根据算式生成图片 Kaptcha BufferedImage
        BufferedImage bufferedImage = kaptcha.createImage(textArray[0]);
        // 5. BufferedImage =》 Base64编码
        //5.1 创建一个FastByteArrayOutputStream
        FastByteArrayOutputStream os = new FastByteArrayOutputStream();
        // 5.2 BufferedImage 内容书写到OS上
        ImageIO.write(bufferedImage,"png",os);
        //5.3
        byte[] byteArray = os.toByteArray();
        //5.4
        String base64Code = Base64Encoder.encode(byteArray);
        // 6. 拼装返回数据
        String codeUrl = "data:image/png;base64," + base64Code;
        CodeVO vo = new CodeVO(uuid, codeUrl);
        // 7. 返回
        return ResultVO.success(vo);
    }
}
