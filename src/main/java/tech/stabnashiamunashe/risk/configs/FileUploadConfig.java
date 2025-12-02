package tech.stabnashiamunashe.risk.configs;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Configuration
@Slf4j
public class FileUploadConfig {

    @Value("${file.upload-dir:uploads/smi-documents}")
    private String uploadDir;

    @PostConstruct
    public void init() {
        try {
            Files.createDirectories(Paths.get(uploadDir));
            log.info("Created upload directory: {}", uploadDir);
        } catch (IOException e) {
            log.error("Could not create upload directory: {}", uploadDir, e);
        }
    }
}