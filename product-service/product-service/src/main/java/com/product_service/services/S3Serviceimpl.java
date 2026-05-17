//package com.product_service.services;
//
//import com.product_service.entity.Brand;
//import com.product_service.entity.Image;
//import com.product_service.repository.BrandRepository;
//import com.product_service.repository.ImageRepository;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//import software.amazon.awssdk.core.sync.RequestBody;
//import software.amazon.awssdk.services.s3.S3Client;
//import software.amazon.awssdk.services.s3.model.PutObjectRequest;
//
//import java.io.IOException;
//
//@Service
//public class S3Serviceimpl implements Imageservice {
//
//    private final S3Client s3Client;
//    private final ImageRepository imageRepository;
//    private final BrandRepository brandRepository;
//
//    @Value("${aws.s3.bucket}")
//    private String bucketName;
//
//    // SINGLE constructor only
//    public S3Serviceimpl(S3Client s3Client,
//                         ImageRepository imageRepository,
//                         BrandRepository brandRepository) {
//
//        this.s3Client = s3Client;
//        this.imageRepository = imageRepository;
//        this.brandRepository = brandRepository;
//    }
//
//    @Override
//    public String uploadFiles(MultipartFile file, int brandId) throws IOException {
//
//        String fileName = System.currentTimeMillis()
//                + "_" + file.getOriginalFilename();
//
//        PutObjectRequest putObjectRequest =
//                PutObjectRequest.builder()
//                        .bucket(bucketName)
//                        .key(fileName)
//                        .contentType(file.getContentType())
//                        .build();
//
//        s3Client.putObject(
//                putObjectRequest,
//                RequestBody.fromBytes(file.getBytes())
//        );
//
//        String url =
//                "https://" + bucketName +
//                        ".s3.amazonaws.com/" + fileName;
//
//        Brand brand = brandRepository.findById(brandId).orElseThrow();
//
//        Image image = new Image();
//        image.setBrand(brand);
//        image.setUrl(url);
//
//        imageRepository.save(image);
//
//        return url;
//    }
//}