package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int logId;

    private String action;

    private String actionTime;

    // GET LOG ID
    public int getLogId() {
        return logId;
    }

    // SET LOG ID
    public void setLogId(int logId) {
        this.logId = logId;
    }

    // GET ACTION
    public String getAction() {
        return action;
    }

    // SET ACTION
    public void setAction(String action) {
        this.action = action;
    }

    // GET ACTION TIME
    public String getActionTime() {
        return actionTime;
    }

    // SET ACTION TIME
    public void setActionTime(String actionTime) {
        this.actionTime = actionTime;
    }
}