package com.hotelmanagement.controller;

import com.hotelmanagement.service.AuditService;

public class AuditController {

    private final AuditService auditService =
            new AuditService();

    // VIEW AUDIT LOGS
    public void viewLogs() {

        auditService.viewLogs();
    }

    // SAVE LOG
    public void saveLog(
            String action
    ) {

        auditService.logAction(
                action
        );
    }
}