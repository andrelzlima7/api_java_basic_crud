package br.com.basiccrud.controller;

import br.com.basiccrud.model.ProductModel;
import br.com.basiccrud.repository.ProductRepository;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class ProductController implements HttpHandler {
    private final ProductRepository repository = new ProductRepository();
    private final Gson gson = new Gson();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        switch (method) {
            case "GET" -> handleGet(exchange);
            case "POST" -> handlePost(exchange);
            case "PUT" -> handlePut(exchange);
            case "DELETE" -> handleDelete(exchange);
            default -> sendResponse(exchange, 405, "Método não permitido");
        }
    }

    private void handleGet(HttpExchange exchange) throws IOException {
        List<ProductModel> items = repository.getAll();
        sendResponse(exchange, 200, gson.toJson(items));
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes());
        ProductModel item = gson.fromJson(body, ProductModel.class);
        repository.create(item);
        sendResponse(exchange, 201, "Item criado com sucesso!");
    }

    private void handlePut(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes());
        ProductModel item = gson.fromJson(body, ProductModel.class);
        repository.update(item);
        sendResponse(exchange, 200, "Item atualizado com sucesso!");
    }

    private void handleDelete(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query != null && query.startsWith("id=")) {
            int id = Integer.parseInt(query.split("=")[1]);
            repository.delete(id);
            sendResponse(exchange, 200, "Item removido com sucesso!");
        } else {
            sendResponse(exchange, 400, "ID inválido");
        }
    }

    private void sendResponse(HttpExchange exchange, int status, String response) throws IOException {
        exchange.sendResponseHeaders(status, response.getBytes().length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes());
        }
    }
}

