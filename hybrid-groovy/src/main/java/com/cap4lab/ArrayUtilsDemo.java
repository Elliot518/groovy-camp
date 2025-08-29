package com.cap4lab;

import groovy.lang.Binding;
import groovy.lang.Closure;
import groovy.lang.GroovyShell;

import java.io.InputStreamReader;

/**
 * @author: Elliot
 * @description:
 * @date: Created in 14:49 2025/8/12
 * @modified by:
 */
public class ArrayUtilsDemo {
  public static void main(String[] args) {
    try {
      // Load Groovy script from resources
      InputStreamReader scriptReader = new InputStreamReader(
              ArrayUtilsDemo.class.getClassLoader().getResourceAsStream("groovy/ArrayUtils.groovy")
      );
      if (scriptReader == null) {
        throw new RuntimeException("Script not found: groovy/ArrayUtils.groovy");
      }

      // Evaluate script and get the function closure
      Binding binding = new Binding();
      GroovyShell shell = new GroovyShell(binding);
      Closure<?> arraySizeFunction = (Closure<?>) shell.evaluate(scriptReader, "ArrayUtils.groovy");

      // Call Groovy function with Java array
      String[] javaArray = {"a", "b", "c"};
      String result = (String) arraySizeFunction.call(javaArray);

      System.out.println("Result from Groovy: " + result);

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}

