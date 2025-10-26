package ru.synergy.academy;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Main {
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        getTodos();
        createTodo();
        updateTodo();
        deleteTodo();
    }

    private static void getTodos() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/todos"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            checkStatus("GET", response.statusCode());

            List<Todo> todos = mapper.readValue(response.body(), new TypeReference<List<Todo>>() {});
            todos.stream().limit(5).forEach(t -> System.out.println(t.getId() + ": " + t.getTitle()));
        } catch (Exception e) {
            handleError("GET", e);
        }
    }

    private static void createTodo() {
        try {
            Todo newTodo = new Todo("Новая задача", false);
            newTodo.setUserId(1); // ← Обязательно для JSONPlaceholder
            String json = mapper.writeValueAsString(newTodo);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/todos"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            checkStatus("POST", response.statusCode());

            Todo created = mapper.readValue(response.body(), Todo.class);
            System.out.println("Создано: " + created);
        } catch (Exception e) {
            handleError("POST", e);
        }
    }

    private static void updateTodo() {
        try {
            Todo updated = new Todo("Обновлённая задача", true);
            updated.setUserId(1); // ← Обязательно
            String json = mapper.writeValueAsString(updated);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/todos/1"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            checkStatus("PUT", response.statusCode());

            Todo result = mapper.readValue(response.body(), Todo.class);
            System.out.println("Обновлено: " + result);
        } catch (Exception e) {
            handleError("PUT", e);
        }
    }

    private static void deleteTodo() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/todos/1"))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("DELETE статус: " + response.statusCode());
        } catch (Exception e) {
            handleError("DELETE", e);
        }
    }

    private static void checkStatus(String method, int status) {
        if (status < 200 || status >= 300) {
            System.out.println(method + " статус: " + status);
        }
    }

    private static void handleError(String method, Exception e) {
        System.err.println(method + " исключение: " + e.getMessage());
        e.printStackTrace();
    }
}