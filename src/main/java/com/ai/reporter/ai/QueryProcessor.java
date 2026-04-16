package com.ai.reporter.ai;

public class QueryProcessor {

 public static String detectIntent(String query){

  query=query.toLowerCase();

  if(query.contains("failed"))
   return "FAILED_TESTS";

  if(query.contains("slow"))
   return "SLOW_TESTS";

  if(query.contains("summary"))
   return "SUMMARY";

  if(query.contains("login"))
   return "LOGIN_FAILURE";

  return "GENERAL";

 }

}