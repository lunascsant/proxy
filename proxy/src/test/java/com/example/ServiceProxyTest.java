package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceProxyTest {
    private ServiceProxy proxy;

    @BeforeEach
    void setUp() {
        proxy = new ServiceProxy();
    }

    @Test
    void testAccessDeniedByDefault() {
        String result = proxy.request("data");
        assertEquals("Access denied", result);
    }

    @Test
    void testAccessGranted() {
        proxy.grantAccess();
        String result = proxy.request("abc");
        assertEquals("RealService processed: abc", result);
    }

    @Test
    void testAccessRevoked() {
        proxy.grantAccess();
        proxy.revokeAccess();
        String result = proxy.request("xyz");
        assertEquals("Access denied", result);
    }

    @Test
    void testMultipleRequestsWithAccess() {
        proxy.grantAccess();
        assertEquals("RealService processed: one", proxy.request("one"));
        assertEquals("RealService processed: two", proxy.request("two"));
    }

    @Test
    void testGrantAndRevokeAccessMultipleTimes() {
        assertEquals("Access denied", proxy.request("a"));
        proxy.grantAccess();
        assertEquals("RealService processed: b", proxy.request("b"));
        proxy.revokeAccess();
        assertEquals("Access denied", proxy.request("c"));
        proxy.grantAccess();
        assertEquals("RealService processed: d", proxy.request("d"));
    }
}

