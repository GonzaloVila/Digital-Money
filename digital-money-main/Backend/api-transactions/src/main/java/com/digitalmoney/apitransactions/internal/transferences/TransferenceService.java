package com.digitalmoney.apitransactions.internal.transferences;

import com.digitalmoney.apitransactions.internal.domains.dto.AccountRecentDTO;
import com.digitalmoney.apitransactions.internal.domains.entity.Transference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TransferenceService {
    Transference createTransference(Transference transference, String userID);
    List<Transference> getAllTransferencesByCVU(String CVU);
    Transference getTransferenceByID(Long id);
    Boolean existsTransference(Long id);
    List<AccountRecentDTO> getRecentAccounts(String userId);
}
