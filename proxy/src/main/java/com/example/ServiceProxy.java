package com.example;

public class ServiceProxy implements Service {
    private final RealService realService;
    private boolean accessGranted;

    public ServiceProxy() {
        this.realService = new RealService();
        this.accessGranted = false;
    }

    public void grantAccess() {
        this.accessGranted = true;
    }

    public void revokeAccess() {
        this.accessGranted = false;
    }

    @Override
    public String request(String data) {
        if (!accessGranted) {
            return "Access denied";
        }
        return realService.request(data);
    }
}

