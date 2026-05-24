package com.hotelmanagement.thread;

import com.hotelmanagement.service.AuditService;

public class AuditLogThread extends Thread {

    private final String action;

    // CONSTRUCTOR
    public AuditLogThread(
            String action
    ) {

        this.action =
                action;
    }

    @Override
    public void run() {

        AuditService auditService =
                new AuditService();

        auditService.logAction(
                action
        );

        System.out.println(
                "\nAudit Log Thread Executed"
        );
    }
}