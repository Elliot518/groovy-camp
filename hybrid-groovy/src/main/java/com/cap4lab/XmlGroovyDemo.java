package com.cap4lab;

import groovy.lang.Binding;
import groovy.lang.Closure;
import groovy.lang.GroovyShell;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * @author: Elliot
 * @description:
 * Demonstrates XML to JSON transformation using Groovy's native capabilities
 * Replaces Jackson ObjectMapper with Groovy's JsonBuilder for JSON serialization
 * @date: Created in 15:25 2025/8/14
 * @modified by:
 */
public class XmlGroovyDemo {
  public static void main(String[] args) {
    try {
      // Load Groovy script
      InputStream scriptStream = XmlGroovyDemo.class.getClassLoader()
              .getResourceAsStream("groovy/XmlBookProcessor.groovy");
      if (scriptStream == null) {
        throw new RuntimeException("Groovy script not found: groovy/XmlBookProcessor.groovy");
      }

      // Initialize GroovyShell and get processing function
      Binding binding = new Binding();
      GroovyShell shell = new GroovyShell(binding);
      Closure<?> processFunction = (Closure<?>) shell.evaluate(
              new InputStreamReader(scriptStream), "XmlBookProcessor.groovy"
      );

      // Load XML file
      InputStream xmlStream = XmlGroovyDemo.class.getClassLoader()
              .getResourceAsStream("hybrid/books.xml");
      if (xmlStream == null) {
        throw new RuntimeException("XML resource not found: hybrid/books.xml");
      }

      // Get JSON output directly from Groovy (no ObjectMapper)
      String jsonOutput = (String) processFunction.call(xmlStream);

      // Print result (matches original Jackson output)
      System.out.println("Transformed JSON:");
      System.out.println(jsonOutput);

    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}







