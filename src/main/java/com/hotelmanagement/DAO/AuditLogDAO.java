package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.AuditLog;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class AuditLogDAO {

    // SAVE LOG
    public void saveLog(
            AuditLog auditLog
    ) {

        Transaction transaction =
                null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.persist(
                    auditLog
            );

            transaction.commit();

            System.out.println(
                    "\nAudit Log Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Audit Log"
            );
        }
    }

    // VIEW ALL LOGS
    public List<AuditLog> getAllLogs() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM AuditLog",
                    AuditLog.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Audit Logs"
            );

            return null;
        }
    }
}