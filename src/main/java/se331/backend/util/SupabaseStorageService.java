package se331.backend.util;

import jakarta.servlet.ServletException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class SupabaseStorageService {

    @Value("${supabase.storage.bucket}")
    String bucketName;

    @Value("${supabase.storage.endpoint_output}")
    String outputUrl;

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddmmssSSS");

    private final S3Client s3Client;
    private final S3Presigner s3Presigner;

    public String uploadFile(MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String safeFilename = originalFilename == null ? "" : originalFilename;

        int lastSlash = Math.max(safeFilename.lastIndexOf('/'), safeFilename.lastIndexOf('\\'));
        if (lastSlash >= 0) {
            safeFilename = safeFilename.substring(lastSlash + 1);
        }

        String baseName = safeFilename;
        String extension = "";
        int lastDot = safeFilename.lastIndexOf('.');
        if (lastDot >= 0) {
            baseName = safeFilename.substring(0, lastDot);
            extension = safeFilename.substring(lastDot).toLowerCase(Locale.ROOT);
        }
        if (baseName.isBlank()) {
            baseName = "image";
        }
        baseName = baseName.replaceAll("[^a-zA-Z0-9-_]", "_");
        String sanitizedFilename = extension.isEmpty() ? baseName : baseName + extension;

        Path tempFile = Files.createTempFile("upload-", extension.isEmpty() ? ".tmp" : extension);
        Files.copy(file.getInputStream(), tempFile, StandardCopyOption.REPLACE_EXISTING);

        String saltFileName = LocalDateTime.now().format(formatter) + "-" + sanitizedFilename;

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(saltFileName)
                .build();

        s3Client.putObject(putObjectRequest, tempFile);

        // String url = s3Client.utilities().getUrl(getUrlRequest).toExternalForm();
        String url = String.format("%s/%s/%s", outputUrl, bucketName, saltFileName);

        Files.delete(tempFile);
        return url;
    }
    public StorageFileDto uploadImage(MultipartFile file) throws ServletException, IOException {
        if (file == null || file.isEmpty()) {
            throw new ServletException("file must not be empty");
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.toLowerCase(Locale.ROOT).startsWith("image/")) {
            throw new ServletException("file must be an image");
        }
        String urlName = this.uploadFile(file);
        return StorageFileDto.builder()
                .name(urlName)
                .build();
    }
}
