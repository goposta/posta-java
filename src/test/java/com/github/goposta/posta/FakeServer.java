package com.github.goposta.posta;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/** A local HTTP server that records the last request and answers with a canned body. */
final class FakeServer implements AutoCloseable {

    private final HttpServer server;

    String method;
    String path;
    String rawQuery;
    String body;

    FakeServer(String contentType, String response) throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            method = exchange.getRequestMethod();
            path = exchange.getRequestURI().getRawPath();
            rawQuery = exchange.getRequestURI().getRawQuery();
            body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            byte[] out = response.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.sendResponseHeaders(200, out.length);
            exchange.getResponseBody().write(out);
            exchange.close();
        });
        server.start();
    }

    PostaClient client() {
        return new PostaClient("http://127.0.0.1:" + server.getAddress().getPort(), "psk_test");
    }

    @Override
    public void close() {
        server.stop(0);
    }
}
