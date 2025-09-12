package top.zjl.service;

import org.springframework.web.multipart.MultipartFile;

public interface OssService {
    void uploadFile(MultipartFile file);
}
