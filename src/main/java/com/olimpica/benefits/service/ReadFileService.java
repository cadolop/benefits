package com.olimpica.benefits.service;

import com.google.common.io.Resources;
import org.apache.logging.log4j.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;

@Service
public class ReadFileService {

    @Autowired
    LogOutputService logOutputService;

    public String readFile(String fileName) {
        final URL url = Resources.getResource(fileName);
        try {
            return Resources.toString(url, StandardCharsets.UTF_8);
        } catch (IOException e) {
            logOutputService.saveLogOutput(
                    ReadFileService.class,
                    Level.ERROR,
                    MessageFormat.format("readFile --error [{0}]", e.getMessage())
            );
            throw new RuntimeException(e);
        }
    }

}
