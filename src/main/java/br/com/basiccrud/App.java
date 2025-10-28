package br.com.basiccrud;

import br.com.basiccrud.controller.ProductController;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class App {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api_java_basic_crud", new ProductController());

        server.setExecutor(null);
        server.start();

        System.out.println("🚀 Servidor rodando em http://localhost:8080/api_java_basic_crud");
    }
}
