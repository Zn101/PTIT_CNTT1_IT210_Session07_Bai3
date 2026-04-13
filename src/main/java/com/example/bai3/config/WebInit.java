package com.example.bai3.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() { return null; }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() { return new String[]{"/"}; }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // [ĐÃ SỬA]: Cập nhật chính xác đường dẫn vào thư mục webapps trên máy của Thành
        String tempFolder = "E:/APP/TOMCAT/apache-tomcat-11.0.20/webapps/RikkeiFood_Temp/";

        MultipartConfigElement config = new MultipartConfigElement(
                tempFolder,            // Nơi lưu nháp
                5242880,               // Max size 1 file (5MB)
                10485760,              // Max size request (10MB)
                0
        );
        registration.setMultipartConfig(config);
    }
}