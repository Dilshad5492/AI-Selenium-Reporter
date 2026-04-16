package com.ai.reporter.ai;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AIClient {

 public static String askAI(String prompt) throws Exception {

  String body = "{ \"model\":\"llama3\", \"prompt\":\""+prompt+"\" }";

  HttpRequest request = HttpRequest.newBuilder()
   .uri(URI.create("http://localhost:11434/api/generate"))
   .header("Content-Type","application/json")
   .POST(HttpRequest.BodyPublishers.ofString(body))
   .build();

  HttpClient client = HttpClient.newHttpClient();

  HttpResponse<String> response =
   client.send(request,HttpResponse.BodyHandlers.ofString());

  return response.body();

 }

}