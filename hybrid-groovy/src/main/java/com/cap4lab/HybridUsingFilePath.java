package com.cap4lab;

import com.cap4lab.model.Person;
import groovy.lang.Binding;
import groovy.lang.Closure;
import groovy.lang.GroovyShell;
import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * @author: Elliot
 * @description:
 * Uses Groovy's JSON parsing instead of Jackson ObjectMapper
 * Reads JSON file and processes data using Groovy
 * @date: Created in 15:29 2025/7/29
 * @modified by:
 */
public class HybridUsingFilePath {
  public static void main(String[] args) {
    try {
      // Step 1: Load Groovy script that handles JSON reading and parsing
      File jsonProcessorScript = new File("src/main/resources/groovy/jsonProcessor.groovy");
      if (!jsonProcessorScript.exists()) {
        throw new RuntimeException("Groovy script not found: " + jsonProcessorScript.getAbsolutePath());
      }

      // Initialize GroovyShell and get the JSON processing function
      Binding binding = new Binding();
      GroovyShell shell = new GroovyShell(binding);
      Closure<?> jsonProcessor = (Closure<?>) shell.evaluate(jsonProcessorScript);

      // Step 2: Read and parse JSON file using Groovy
      File jsonFile = new File("src/main/resources/hybrid/people.json");
      if (!jsonFile.exists()) {
        throw new RuntimeException("JSON file not found: " + jsonFile.getAbsolutePath());
      }

      // Get parsed people list from Groovy
      @SuppressWarnings("unchecked")
      List<Map<String, Object>> personList = (List<Map<String, Object>>) jsonProcessor.call(jsonFile);

      // Step 3: Prepare binding for transformation script
      Binding transformBinding = new Binding();
      transformBinding.setVariable("people", personList);

      // Step 4: Execute transformation script
      GroovyShell transformShell = new GroovyShell(transformBinding);
      File transformScript = new File("src/main/resources/groovy/transform.groovy");
      if (!transformScript.exists()) {
        throw new RuntimeException("Transformation script not found: " + transformScript.getAbsolutePath());
      }

      @SuppressWarnings("unchecked")
      List<Map<String, Object>> result = (List<Map<String, Object>>) transformShell.evaluate(transformScript);

      // Step 5: Print transformed result
      System.out.println("Transformed Data:");
      result.forEach(System.out::println);

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}



