package com.intellij;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.*;

public abstract class DynamicBundle {
    private final String myBundlePath;
    private ResourceBundle myBundle;

    protected DynamicBundle(String bundlePath) {
        this.myBundlePath = bundlePath;
        this.myBundle = loadBundle(bundlePath);
    }

    private ResourceBundle loadBundle(String bundlePath) {
        ResourceBundle bundle = loadBundleWithLocale(bundlePath, Locale.getDefault());
        if (bundle != null) {
            return bundle;
        }
        return loadBundleWithLocale(bundlePath, null);
    }

    private ResourceBundle loadBundleWithLocale(String bundlePath, Locale locale) {
        String resourcePath = bundlePath.replace('.', '/');

        if (locale != null && !locale.getLanguage().isEmpty()) {
            String localizedPath = resourcePath + "_" + locale.getLanguage();
            if (!locale.getCountry().isEmpty()) {
                localizedPath += "_" + locale.getCountry();
            }
            localizedPath += ".properties";

            ResourceBundle bundle = loadUtf8Bundle(localizedPath);
            if (bundle != null) {
                return bundle;
            }

            String langOnlyPath = resourcePath + "_" + locale.getLanguage() + ".properties";
            bundle = loadUtf8Bundle(langOnlyPath);
            if (bundle != null) {
                return bundle;
            }
        }

        String defaultPath = resourcePath + ".properties";
        return loadUtf8Bundle(defaultPath);
    }

    private ResourceBundle loadUtf8Bundle(String resourcePath) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            return null;
        }

        try (InputStream input = classLoader.getResourceAsStream(resourcePath)) {
            if (input == null) {
                return null;
            }
            try (Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
                final Properties props = new Properties();
                props.load(reader);

                return new ResourceBundle() {
                    @Override
                    protected Object handleGetObject(String key) {
                        return props.getProperty(key);
                    }

                    @Override
                    @SuppressWarnings("unchecked")
                    public Enumeration<String> getKeys() {
                        return (Enumeration<String>) (Enumeration<?>) props.keys();
                    }

                    @Override
                    protected Set<String> handleKeySet() {
                        return props.stringPropertyNames();
                    }
                };
            }
        } catch (IOException e) {
            return null;
        }
    }

    public String getMessage(String key, Object... params) {
        if (myBundle == null) {
            return key;
        }
        try {
            String message = myBundle.getString(key);
            if (params.length == 0) {
                return message;
            }
            return java.text.MessageFormat.format(message, params);
        } catch (MissingResourceException e) {
            return key;
        }
    }

    protected String getBundleBaseName() {
        return myBundlePath;
    }
}
