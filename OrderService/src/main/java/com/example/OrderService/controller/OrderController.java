package com.example.OrderService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @GetMapping("/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        HttpURLConnection httpURLConnection = null;
        try {
            String url = "http://localhost:8082/products/" + id;
            //Setting http request method and header
            URL obj = new URL(url);
            httpURLConnection = (HttpURLConnection) obj.openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            httpURLConnection.setConnectTimeout(100);
            httpURLConnection.setReadTimeout(500);
            BufferedReader in = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String responseLine;
            while ((responseLine = in.readLine()) != null) {
                response.append(responseLine);
            }
            in.close();
            System.out.println("Response :" + response.toString());
        } catch (Exception e) {
//            throw new RuntimeException(e);
        }
        finally{
            if(httpURLConnection != null){
                httpURLConnection.disconnect();
            }
        }
        return ResponseEntity.ok("order call successfully");
    }
}
