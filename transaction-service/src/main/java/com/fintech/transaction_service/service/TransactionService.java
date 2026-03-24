package com.fintech.transaction_service.service;

import com.fintech.transaction_service.client.AccountClient;
import com.fintech.transaction_service.dto.TransactionResponse;
import com.fintech.transaction_service.entity.Transaction;
import com.fintech.transaction_service.enumtype.TransactionType;
import com.fintech.transaction_service.repository.TransactionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.fintech.transaction_service.dto.AuditEvent;
import com.fintech.transaction_service.kafka.AuditEventProducer;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountClient accountClient;
    private final AuditEventProducer auditEventProducer;

    @CircuitBreaker(name = "accountService", fallbackMethod = "transferFallback")
    @Transactional
    public void transfer(String fromAccount, String toAccount, Double amount) {

        String authHeader = ((ServletRequestAttributes) RequestContextHolder
                .getRequestAttributes())
                .getRequest()
                .getHeader("Authorization");

        accountClient.updateBalance(authHeader, fromAccount, -amount);
        accountClient.updateBalance(authHeader, toAccount, amount);

        Transaction transaction = Transaction.builder()
                .fromAccount(fromAccount)
                .toAccount(toAccount)
                .amount(amount)
                .type(TransactionType.TRANSFER)
                .createdAt(LocalDateTime.now())
                .build();

        transactionRepository.save(transaction);

        auditEventProducer.sendAuditEvent(AuditEvent.builder()
                .username(fromAccount)
                .action("TRANSFER")
                .service("transaction-service")
                .status("SUCCESS")
                .details("Transferred " + amount + " from " + fromAccount + " to " + toAccount)
                .build());
    }

    public void transferFallback(String fromAccount, String toAccount,
                                 Double amount, Exception ex) {
        auditEventProducer.sendAuditEvent(AuditEvent.builder()
                .username(fromAccount)
                .action("TRANSFER")
                .service("transaction-service")
                .status("FAILED")
                .details("Account service unavailable")
                .build());
        throw new RuntimeException("Account service is temporarily unavailable");
    }

    public List<TransactionResponse> getTransactionsByAccount(String accountNumber) {
        return transactionRepository
                .findByFromAccountOrToAccount(accountNumber, accountNumber)
                .stream()
                .map(tx -> new TransactionResponse(
                        tx.getFromAccount(),
                        tx.getToAccount(),
                        tx.getAmount(),
                        tx.getCreatedAt()
                ))
                .toList();
    }
}