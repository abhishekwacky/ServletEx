package org.demo;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;

public class App {

    public static void main(String[] args) throws LifecycleException {

        System.out.println("1. Application started");

        Tomcat tomcat = new Tomcat();

        // Create HTTP connector explicitly
        Connector connector = new Connector();
        connector.setPort(8080);

        tomcat.getService().addConnector(connector);
        tomcat.setConnector(connector);

        System.out.println("2. Connector created on port 8080");

        Context ctx = tomcat.addContext("", null);

        Tomcat.addServlet(ctx, "HelloServlet", new HelloServlet());
        ctx.addServletMappingDecoded("/hello", "HelloServlet");

        System.out.println("3. Servlet registered at /hello");

        tomcat.start();

        System.out.println("4. Tomcat started");

        tomcat.getServer().await();

        System.out.println("5. Server stopped");
    }
}