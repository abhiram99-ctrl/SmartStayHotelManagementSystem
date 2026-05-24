package com.hotelmanagement.service;

import com.hotelmanagement.DAO.AuditLogDAO;
import com.hotelmanagement.entity.AuditLog;

import java.time.LocalDateTime;
import java.util.List;

public class AuditService {

    private final AuditLogDAO auditLogDAO =
            new AuditLogDAO();

    // SAVE LOG
    public void logAction(
            String action
    ) {

        AuditLog auditLog =
                new AuditLog();

        auditLog.setAction(
                action
        );

        auditLog.setActionTime(
                LocalDateTime.now()
                        .toString()
        );

        auditLogDAO.saveLog(
                auditLog
        );

        System.out.println(
                "\nAudit Log Saved"
        );
    }

    // VIEW LOGS
    public void viewLogs() {

        List<AuditLog> logs =
                auditLogDAO.getAllLogs();

        if (logs == null
                || logs.isEmpty()) {

            System.out.println(
                    "\nNo Audit Logs Found"
            );

            return;
        }

        System.out.println(
                "\n===== AUDIT LOGS ====="
        );

        for (AuditLog log : logs) {

            System.out.println(
                    "\nLog ID : "
                            + log.getLogId()
            );

            System.out.println(
                    "Action : "
                            + log.getAction()
            );

            System.out.println(
                    "Time : "
                            + log.getActionTime()
            );
        }
    }
}