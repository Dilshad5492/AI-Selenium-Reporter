package com.ai.reporter.report;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.ITestResult;

import java.io.File;
import java.util.*;

public class ResultWriter {

 static List<Map<String,Object>> results = new ArrayList<>();

 public static void write(ITestResult result,String status){

  try{

   Map<String,Object> data=new HashMap<>();

   data.put("testName",result.getName());
   data.put("status",status);
   data.put("duration",
           result.getEndMillis()-result.getStartMillis());
   data.put("className",
           result.getTestClass().getName());

   results.add(data);

   ObjectMapper mapper=new ObjectMapper();

   mapper.writerWithDefaultPrettyPrinter()
         .writeValue(new File("test-results.json"),results);

  }catch(Exception e){
   e.printStackTrace();
  }

 }
}