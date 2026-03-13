package com.lingyu.controller;

import com.lingyu.pojo.Result;
import com.lingyu.utils.AliOssUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/upload")
public class FileUpdateController {
    @Autowired
    private AliOssUtil aliOssUtil;
    
    @PostMapping
    public Result<String> upload(MultipartFile file) throws Exception {
      //将文件内容存储在本地磁盘
        String originalFilename = file.getOriginalFilename();
        //保证文件名字唯一，添加uuid
        String filename= UUID.randomUUID().toString()+originalFilename.substring(originalFilename.lastIndexOf("."));
//        file.transferTo(new File("C:\\Users\\杨凌宇\\Desktop\\新建文件夹\\"+filename));
        String url=aliOssUtil.uploadFile(filename,file.getInputStream());
        return Result.success(url);
    }
}
