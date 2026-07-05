package com.xushu.rag.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "file.local")
public class LocalStorageProperties {

    private String storePath = "data/files";

}
