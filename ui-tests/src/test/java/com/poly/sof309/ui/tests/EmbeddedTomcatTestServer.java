package com.poly.sof309.ui.tests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

final class EmbeddedTomcatTestServer {
    private Tomcat tomcat;
    private String baseUrl;

    void start() throws Exception {
        Path war = Path.of(requiredProperty("test.app.war")).toAbsolutePath();
        if (!Files.isRegularFile(war)) {
            throw new IllegalStateException("Application WAR does not exist: " + war);
        }

        Path baseDirectory = Path.of("target", "embedded-tomcat").toAbsolutePath();
        Files.createDirectories(baseDirectory);
        Path appBase = baseDirectory.resolve("webapps");
        Files.createDirectories(appBase);

        tomcat = new Tomcat();
        tomcat.setBaseDir(baseDirectory.toString());
        tomcat.setPort(0);
        tomcat.getHost().setAppBase(appBase.toString());
        tomcat.getConnector();
        Context context = tomcat.addWebapp("", war.toString());
        context.setParentClassLoader(Thread.currentThread().getContextClassLoader());
        tomcat.start();

        int port = tomcat.getConnector().getLocalPort();
        baseUrl = "http://127.0.0.1:" + port;
        verifyReadiness();
    }

    String getBaseUrl() {
        if (baseUrl == null) {
            throw new IllegalStateException("The embedded Tomcat server has not started.");
        }
        return baseUrl;
    }

    void stop() throws Exception {
        if (tomcat != null) {
            tomcat.stop();
            tomcat.destroy();
        }
    }

    private void verifyReadiness() throws Exception {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(2))
                .build();
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/dang-nhap"))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();
        IOException lastConnectionError = null;

        for (int attempt = 0; attempt < 20; attempt++) {
            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                if (response.statusCode() == 200 && response.body().contains("Đăng nhập Cư dân")) {
                    return;
                }
                throw new IllegalStateException(
                        "Login page readiness check returned HTTP " + response.statusCode());
            } catch (IOException e) {
                lastConnectionError = e;
                Thread.sleep(250);
            }
        }

        throw new IllegalStateException("Embedded Tomcat did not serve the login page.", lastConnectionError);
    }

    private static String requiredProperty(String name) {
        String value = System.getProperty(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required system property is missing: " + name);
        }
        return value;
    }
}
