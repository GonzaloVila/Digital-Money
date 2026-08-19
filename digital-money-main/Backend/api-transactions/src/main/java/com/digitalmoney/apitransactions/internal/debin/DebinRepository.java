package com.digitalmoney.apitransactions.internal.debin;

import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DebinRepository extends JpaRepository<Debin, Long> {
    List<Debin> findAllByDestinyAccount(String destinyAccount);
}
