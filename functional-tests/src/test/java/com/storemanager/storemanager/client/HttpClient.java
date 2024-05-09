package com.storemanager.storemanager.client;

import com.storemanager.storemanager.product.model.promo.PromoApiResponse;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

public class HttpClient {

    private RestTemplate restTemplate;
    private static HttpClient instance;

    public static HttpClient getInstance() {
        if (instance == null) {
            instance = new HttpClient();
        }
        return instance;
    }

    public HttpClient() {
        this.restTemplate = new RestTemplate();
    }

    public <T> ResponseEntity<T> doGet(String url, Class<T> tClass) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        return restTemplate.exchange(url, HttpMethod.GET, requestEntity, tClass);
    }

    public <T> ResponseEntity<T> doPost(String url, String body, Class<T> tClass) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
        return restTemplate.exchange(url, HttpMethod.POST, requestEntity, tClass);
    }

    public <T> ResponseEntity<T> doPost(String url, String token, String body, Class<T> tClass) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
        headers.add("token", token);
        HttpEntity<String> requestEntity = new HttpEntity<>(body, headers);
        return restTemplate.exchange(url, HttpMethod.POST, requestEntity, tClass);
    }
}
