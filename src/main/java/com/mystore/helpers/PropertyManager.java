package com.mystore.helpers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyManager {

    private static final Logger logger = LoggerFactory.getLogger(PropertyManager.class);
    private static volatile PropertyManager instance;
    private static final Object lock = new Object();

    private String google;
    private String herokuapp;
    private String elmir;

    public static PropertyManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    PropertyManager pm = new PropertyManager();
                    pm.loadData();
                    instance = pm;
                }
            }
        }
        return instance;
    }

    private void loadData() {
        Properties prop = new Properties();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) {
                throw new IOException("config.properties not found in classpath");
            }
            prop.load(is);
        } catch (IOException e) {
            logger.error("Failed to load config.properties: {}", e.getMessage());
        }
        google = prop.getProperty("google.url");
        herokuapp = prop.getProperty("herokuapp.url");
        elmir = prop.getProperty("elmir.url");
    }

    public String getGoogle() {
        return google;
    }

    public String getHerokuapp() {
        return herokuapp;
    }

    public String getElmir() {
        return elmir;
    }
}
