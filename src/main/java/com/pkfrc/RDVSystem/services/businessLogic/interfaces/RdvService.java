package com.pkfrc.RDVSystem.services.businessLogic.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.RdvUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RdvResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RdvService {
    @Transactional
    RdvResponse createRdv(RdvRequest request);

    RdvResponse getRdvByRef(String refRdv);

    List<RdvResponse> getAllRdvs();

    List<RdvResponse> getRdvsByClient(String clientEmail);

    @Transactional
    RdvResponse updateRdv(RdvUpdateRequest request);

    @Transactional
    void cancelRdv(String refRdv, Long version);
}
