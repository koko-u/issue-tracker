package jp.co.kokou.issuetracker.shared.sql;

import lombok.RequiredArgsConstructor;

import org.jspecify.annotations.NonNull;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Component
@RequiredArgsConstructor
public class SqlLoader {
    private static final String SQL_DIR = "classpath:sql/";

    private final ResourceLoader resourceLoader;
    private final ConcurrentMap<String, String> sqlCache = new ConcurrentHashMap<>();

    @NonNull
    public String load(@NonNull String path) {
        return sqlCache.computeIfAbsent(path, this::loadResource);
    }

    @NonNull
    private String loadResource(@NonNull String path) {
        try {
            return resourceLoader
                    .getResource(SQL_DIR + path)
                    .getContentAsString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load SQL file: " + path, e);
        }
    }
}
