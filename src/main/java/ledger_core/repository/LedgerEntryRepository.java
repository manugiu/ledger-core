package ledger_core.repository;

import ledger_core.domain.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, UUID> {

    public List<LedgerEntry> findByAccountIdOrderByCreatedAtDesc(UUID id);

    public boolean existsByIdempotencyKey(String ik);


}
