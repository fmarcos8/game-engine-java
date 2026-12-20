package com.engine.asset;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class ResourceLoader {
    private ResourceLoader() {}

    public static String readText(String path) {
        try(InputStream in = ResourceLoader.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalArgumentException("Recurso nao encontrado: " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Falha ao ler recurso: " + path, e);
        }
    }
}
