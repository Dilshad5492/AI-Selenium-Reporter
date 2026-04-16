package com.ai.reporter.report;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.*;

public class JsonAnalyzer {

 public static List<Map<String,Object>> readResults(){

  try{

   ObjectMapper mapper=new ObjectMapper();

   return mapper.readValue(
     new File("test-results.json"),
     List.class
   );

  }catch(Exception e){

   e.printStackTrace();
   return new ArrayList<>();

  }

 }
}