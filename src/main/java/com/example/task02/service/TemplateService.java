package com.example.task02.service;

import freemarker.core.ParseException;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import freemarker.template.TemplateNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;

import java.io.IOException;
import java.lang.module.Configuration;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TemplateService {

    private final FreeMarkerConfigurer freeMarkerConfigurer;
    public String render(String templateName, Map<String , Object> model){
        try{
            Template template = freeMarkerConfigurer.getConfiguration().getTemplate(templateName);
            return FreeMarkerTemplateUtils.processTemplateIntoString(template, model);
        } catch (Exception e) {
            throw new RuntimeException("Failed to render template : " + templateName, e);
        }
    }

}
