package com.pkfrc.RDVSystem.services.reporting;

import com.pkfrc.RDVSystem.definitions.enums.ImportanceNiveau;
import com.pkfrc.RDVSystem.models.Reporting;
import com.pkfrc.RDVSystem.models.repository.ReportingRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;


import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class PersistenceReportingAspect {
    private final ReportingRepository reportingRepository;
    @Pointcut("execution(* com.pkfrc.RDVSystem.service..*.create*(..)) || " +
            "execution(* com.pkfrc.RDVSystem.service..*.update*(..)) || " +
            "execution(* com.pkfrc.RDVSystem.service..*.cancel*(..))")
    public void persistenceOperations() {
    }
    @AfterReturning(pointcut = "persistenceOperations()", returning = "result")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logSuccessPersistence(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String typeOp = determineOperationType(methodName);

        Reporting log = Reporting.builder().dateCreation(LocalDateTime.now())
                .typeOperation(typeOp)
                .statut("SUCCESS")
                .niveauImportance(typeOp.equals("CREATION") ? ImportanceNiveau.LOW : ImportanceNiveau.MEDIUM)
                .description("Exécution réussie de la méthode [" + methodName + "]. Objet traité persistant.")
                .build();

        reportingRepository.save(log);
    }


    @AfterThrowing(pointcut = "persistenceOperations()", throwing = "exception")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logFailurePersistence(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String typeOp = determineOperationType(methodName);
        Reporting log = Reporting.builder()
                .dateCreation(LocalDateTime.now())
                .typeOperation(typeOp)
                .statut("FAILURE")
                .niveauImportance(ImportanceNiveau.HIGH)
                .description("Échec de l'opération [" + methodName + "]. Cause : " + exception.getMessage())
                .build();

        reportingRepository.save(log);
    }

    private String determineOperationType(String methodName) {
        if (methodName.toLowerCase().contains("create")) return "CREATION";
        if (methodName.toLowerCase().contains("update")) return "MISE_A_JOUR";
        if (methodName.toLowerCase().contains("cancel")) return "ANNULATION";
        return "AUTRE";
    }
}
