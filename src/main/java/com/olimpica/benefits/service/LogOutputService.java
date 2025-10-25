package com.olimpica.benefits.service;

import com.olimpica.benefits.model.LogOutput;
import com.olimpica.benefits.model.LogOutputRepository;
import com.olimpica.benefits.enums.ConsoleEnum;
import org.apache.logging.log4j.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import static org.apache.logging.log4j.Level.DEBUG;
import static org.apache.logging.log4j.Level.ERROR;
import static org.apache.logging.log4j.Level.INFO;
import static org.apache.logging.log4j.Level.TRACE;
import static org.apache.logging.log4j.Level.WARN;

@Service
public class LogOutputService {

    private final Logger logger = LoggerFactory.getLogger(LogOutputService.class);

    @Value("${olimpica.benefits.logs.console}")
    private String CONSOLE;

    @Autowired
    LogOutputRepository logOutputRepository;

    public void saveLogOutput(Class<?> logClass, Level level, String message) {
        if (message.length() > 255) message = message.substring(0,254);
        if (CONSOLE.equals(ConsoleEnum.CONSOLE.name())) {
            if (level.equals(TRACE)) {
                logger.trace("{} {} {}", logClass.getName(), level.name(), message);
            } else if (level.equals(DEBUG)) {
                logger.debug("{} {} {}", logClass.getName(), level.name(), message);
            } else if (level.equals(INFO)) {
                logger.info("{} {} {}", logClass.getName(), level.name(), message);
            } else if (level.equals(WARN)) {
                logger.warn("{} {} {}", logClass.getName(), level.name(), message);
            } else if (level.equals(ERROR)) {
                logger.error("{} {} {}", logClass.getName(), level.name(), message);
            }
        } else if (CONSOLE.equals(ConsoleEnum.DATABASE.name())) logOutputRepository.save(new LogOutput(logger.getName(), level.name(), message));
    }

}
