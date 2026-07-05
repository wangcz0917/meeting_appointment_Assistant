package com.xushu.rag.utils;

import com.xushu.rag.config.LocalStorageProperties;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@Component
public class LocalStorageUtil {

    private static final String LOCAL_URL_PREFIX = "local://";

    private final LocalStorageProperties localStorageProperties;

    public LocalStorageUtil(LocalStorageProperties localStorageProperties) {
        this.localStorageProperties = localStorageProperties;
    }

    @SneakyThrows
    public String upload(byte[] bytes, String objectName) {
        Path targetPath = getLocalFilePath(objectName);
        Files.createDirectories(targetPath.getParent());
        Files.write(targetPath, bytes);
        log.info("文件保存到本地：{}", targetPath.toAbsolutePath());
        return LOCAL_URL_PREFIX + extractObjectName(objectName);
    }

    @SneakyThrows
    public boolean delete(String objectName) {
        Files.deleteIfExists(getLocalFilePath(extractObjectName(objectName)));
        return true;
    }

    public Path download(String objectName) {
        Path filePath = getLocalFilePath(extractObjectName(objectName));
        if (!Files.exists(filePath)) {
            throw new RuntimeException("本地文件不存在：" + filePath.toAbsolutePath());
        }
        log.info("本地文件路径：{}", filePath.toAbsolutePath());
        return filePath;
    }

    private Path getLocalFilePath(String objectName) {
        String storePath = localStorageProperties.getStorePath();
        Path basePath = Paths.get(StringUtils.hasText(storePath) ? storePath : "data/files");
        return basePath.resolve(extractObjectName(objectName)).normalize();
    }

    private String extractObjectName(String objectName) {
        if (!StringUtils.hasText(objectName)) {
            throw new IllegalArgumentException("文件名不能为空");
        }
        if (objectName.startsWith(LOCAL_URL_PREFIX)) {
            return objectName.substring(LOCAL_URL_PREFIX.length());
        }
        int lastSlashIndex = objectName.lastIndexOf('/');
        return lastSlashIndex == -1 ? objectName : objectName.substring(lastSlashIndex + 1);
    }
}
