package com.example;

public class RealService implements Service {
    @Override
    public String request(String data) {
        return "RealService processed: " + data;
    }
}

