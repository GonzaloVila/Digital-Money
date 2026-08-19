package com.digitalmoney.apitransactions.internal.transferences;

import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Collection;

public interface TransferenceRepository extends JpaRepository<Transference, Long> {
    @Query("FROM Transference t WHERE t.originAccount = ?1 OR t.destinyAccount = ?1")
    Collection<Transference> findAllByCVU(String CVU);

    Collection<Transference> findAllByUserId(String userId);

}
