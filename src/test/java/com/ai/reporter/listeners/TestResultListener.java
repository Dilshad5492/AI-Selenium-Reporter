
package com.ai.reporter.listeners;

import org.testng.*;
import com.ai.reporter.report.ResultWriter;

public class TestResultListener implements ITestListener {

 public void onTestSuccess(ITestResult result){

  ResultWriter.write(result,"PASS");

 }

 public void onTestFailure(ITestResult result){

  ResultWriter.write(result,"FAIL");

 }

}
