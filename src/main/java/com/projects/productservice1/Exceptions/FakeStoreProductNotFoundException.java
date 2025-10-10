package com.projects.productservice1.Exceptions;

public class FakeStoreProductNotFoundException extends RuntimeException {
    public FakeStoreProductNotFoundException(String message) {
        super(message);
    }
}
