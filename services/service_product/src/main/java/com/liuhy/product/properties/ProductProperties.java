package com.liuhy.product.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "title")
@Data
public class ProductProperties {

    String fontSize;
}
