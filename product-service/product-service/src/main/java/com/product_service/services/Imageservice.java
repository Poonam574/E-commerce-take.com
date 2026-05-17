package com.product_service.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public interface Imageservice {
    public String uploadFiles(MultipartFile fil, int barndId) throws IOException;
}
