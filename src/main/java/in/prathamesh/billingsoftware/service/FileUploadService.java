package in.prathamesh.billingsoftware.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {

    String uploadFile(MultipartFile file, String folder);

    boolean deleteFile(String imgUrl);
}
