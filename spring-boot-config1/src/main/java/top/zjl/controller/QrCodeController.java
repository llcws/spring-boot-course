package top.zjl.controller;

import cn.hutool.core.img.ImgUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;

/**
 * @Author: zjl
 */
@Slf4j
@RestController
public class QrCodeController {
        @Value("${custom.qrcode.path}")
        private String content;

        @GetMapping("/qrcode")
        public ResponseEntity<byte[]> generateQrCode() {
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                // 生成二维码并写入输出流
                QrCodeUtil.generate(content, 200, 200, ImgUtil.IMAGE_TYPE_PNG,bos);
                byte[] bytes = bos.toByteArray();
                org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
                //bmp png jpg gif
                headers.setContentType(MediaType.IMAGE_PNG);
                return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
        }
}
