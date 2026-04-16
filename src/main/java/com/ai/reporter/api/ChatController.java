package com.ai.reporter.api;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

import com.ai.reporter.report.JsonAnalyzer;
import com.ai.reporter.ai.QueryProcessor;
import com.ai.reporter.ai.AIClient;

@RestController
public class ChatController {

 @PostMapping("/ask")
 public String ask(@RequestBody String query) throws Exception {

  String intent = QueryProcessor.detectIntent(query);

  List<Map<String,Object>> results =
          JsonAnalyzer.readResults();

  if(results.isEmpty())
   return "No test execution data found. Run tests first.";

  // SHOW FAILED TESTS
  if(intent.equals("FAILED_TESTS")) {

   List<Map<String,Object>> failed =
     results.stream()
      .filter(r -> r.get("status").equals("FAIL"))
      .collect(Collectors.toList());

   return failed.toString();
  }

  // SHOW TOP 5 SLOW TESTS
  if(intent.equals("SLOW_TESTS")) {

   results.sort((a,b)->

     ((Integer)b.get("duration"))
      -((Integer)a.get("duration"))
   );

   return results.stream()
           .limit(5)
           .toList()
           .toString();
  }

  // GENERATE SUMMARY USING AI
  if(intent.equals("SUMMARY")) {

   return AIClient.askAI(
     "Generate test execution summary from: "
     + results.toString()
   );
  }

  // DEFAULT → fallback to AI
  return AIClient.askAI(query);
 }
}