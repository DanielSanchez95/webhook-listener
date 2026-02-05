package com.acme.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Enumeration;

@RestController
public class CatchAllController {
    
    private static final Logger log = LoggerFactory.getLogger(CatchAllController.class);

    @RequestMapping(
            path = "/**",
            method = {
                    RequestMethod.GET,
                    RequestMethod.POST,
                    RequestMethod.PUT,
                    RequestMethod.PATCH,
                    RequestMethod.DELETE,
                    RequestMethod.OPTIONS,
                    RequestMethod.HEAD
            }
    )
    public ResponseEntity<Void> catchAll(HttpServletRequest request) throws IOException {

        // Method + full path
        log.info("Method: {}", request.getMethod());
        log.info("URI: {}", request.getRequestURI());
        log.info("Query: {}", request.getQueryString());

        // Headers
        Enumeration<String> headers = request.getHeaderNames();
        while (headers.hasMoreElements()) {
            String name = headers.nextElement();
            log.info("Header {} = {}", name, request.getHeader(name));
        }

        // Body
        StringBuilder body = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            body.append(line);
        }

        log.info("Body: {}", body.length() > 0 ? body : "<empty>");

        return ResponseEntity.ok().build();
    }
}
