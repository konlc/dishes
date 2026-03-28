package com.etoak.config;

import com.etoak.common.core.properties.ImageProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.config.ResourceHandlerRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;

@Service
public class StaticResourceConfig implements WebFluxConfigurer {

    @Autowired
    ImageProperties imageProperties;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String mapping = imageProperties.getMapping().endsWith("/") ?
                imageProperties.getMapping() + "**" :
                imageProperties.getMapping() + "/**";

        String location = imageProperties.getLocations().endsWith("/") ?
                imageProperties.getLocations() :
                imageProperties.getLocations() + "/";
        registry.addResourceHandler(mapping).addResourceLocations("file:" + location);
    }
}
