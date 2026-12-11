package ledger_core.service;

import jakarta.transaction.Transactional;
import ledger_core.domain.Account;
import ledger_core.domain.LedgerEntry;
import ledger_core.repository.AccountRepository;
import ledger_core.repository.LedgerEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LedgerService {

    private final AccountRepository accountRepository;

    private final LedgerEntryRepository ledgerEntryRepository;

    private String currencyNormalizer(String curr) throws IllegalArgumentException {
        if (curr == null || curr.isBlank()) {
            throw new IllegalArgumentException("Currency must not be null");
        }
        return curr.toUpperCase().strip();
    }

    @Transactional
    public Account createAccount(UUID userId, String currency) {
        return accountRepository.save(Account.builder().userId(userId).currency(currencyNormalizer(currency)).balance(BigDecimal.ZERO).build());
    }

    @Transactional
    public List<LedgerEntry> searchAccountHistory(UUID accountId) throws RuntimeException {
        if (accountRepository.existsById(accountId)) {
            return ledgerEntryRepository.findByAccountIdOrderByCreatedAtDesc(accountId);
        }
        throw new RuntimeException("Account does not exist");
    }

    @Transactional
    public void deposit(UUID accountId, BigDecimal amount, String idempotencyKey) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Amount must be indicated");
        if (idempotencyKey == null || idempotencyKey.isBlank()) throw new IllegalArgumentException("Que pongo aca?")
        if (ledgerEntryRepository.existsByIdempotencyKey(idempotencyKey)) throw new RuntimeException("No se");
        Optional<Account> acc = accountRepository.findByIdForUpdate(accountId);
    }


    @Transactional
    public void transfer(UUID fromAccountId, UUID toAccountId, BigDecimal amount, String idempotencyKey) {

    }


}

