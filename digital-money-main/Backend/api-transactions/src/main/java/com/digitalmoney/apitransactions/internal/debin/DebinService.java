package com.digitalmoney.apitransactions.internal.debin;

import com.digitalmoney.apitransactions.internal.domains.entity.Debin;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface DebinService {
    Debin createDebin(Debin debin, String userID);
    List<Debin> getAllByDestinyAccount(String destinyAccount);

    Debin getDebinByID(Long id);

    Boolean existsDebin(Long id);
}
