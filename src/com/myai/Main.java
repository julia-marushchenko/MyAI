/**
 *  Java program to ask chat-GPT 4 a question.
 */

package com.myai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) throws IOException, InterruptedException {

        // Creating key for AI access.
        var apiKey = System.getenv("OPENAI_API_KEY");

        // Creating a request.
        var text = """
                {
                "model": "gpt-4",
                "messages": [
                {"role": "user", "content": "Write a weather in London"},
                {"role": "system","content": "Don't worry"}
                ],
                "max_tokens": 11,
                "n": 3
                }
                """;

        // Creating Http request.
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://lapi.openai.com/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer" + apiKey)
                .POST(HttpRequest.BodyPublishers.ofString(text))
                .build();

        // Creating client instance.
        var client = HttpClient.newHttpClient();

        // Getting the response from AI.
        var response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Printing the response to console.
        System.out.println(response.body());

    }
}