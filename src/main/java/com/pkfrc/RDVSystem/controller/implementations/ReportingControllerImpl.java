package com.pkfrc.RDVSystem.controller.implementations;

import com.pkfrc.RDVSystem.utils.MainResponse;
import com.pkfrc.RDVSystem.controller.interfaces.ReportingController;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.definitions.DTO.response.ReportingResponse;
import com.pkfrc.RDVSystem.models.repository.ReportingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReportingControllerImpl implements ReportingController {
    private final ReportingRepository reportingRepository;
    @Override
    public ResponseEntity<ApiResponseDto> getPersistenceLogs() {
        List<ReportingResponse> logs = reportingRepository.findAll().stream()
                .map(r -> new ReportingResponse(
                        r.getId(),
                        r.getDateCreation(),
                        r.getTypeOperation(),
                        r.getStatut(),
                        r.getNiveauImportance().name(),
                        r.getDescription()
                )).toList();
        return MainResponse.responseOk(logs);
    }
}
