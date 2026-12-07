package ma.enset.transferservice.query.repositories;

import ma.enset.transferservice.query.entities.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository
        extends JpaRepository<TransferEntity, String> {
}