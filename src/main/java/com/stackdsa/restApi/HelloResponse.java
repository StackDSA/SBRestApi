package com.stackdsa.restApi;

public class HelloResponse {
    String name;

    public HelloResponse(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
