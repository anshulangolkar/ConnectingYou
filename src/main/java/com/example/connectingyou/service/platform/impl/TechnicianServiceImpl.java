package com.example.connectingyou.service.platform.impl;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import com.example.connectingyou.dto.platform.techniciancontroller.request.MeterInstallationStatusRequestDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.AssignedMeterInstallationsResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationStatusResponseDto;
import com.example.connectingyou.dto.platform.techniciancontroller.response.MeterInstallationsDetailsResponseDto;
import com.example.connectingyou.entity.platform.*;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;
import com.example.connectingyou.exception.NotFoundException;
import com.example.connectingyou.exception.ServerSideException;
import com.example.connectingyou.mappings.platform.TechnicianControllerMapping;
import com.example.connectingyou.repository.platform.AreaRepository;
import com.example.connectingyou.repository.platform.CustomerMeterInstallationRepository;
import com.example.connectingyou.repository.platform.UsersRepository;
import com.example.connectingyou.service.common.CommonService;
import com.example.connectingyou.service.platform.TechnicianService;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TechnicianServiceImpl implements TechnicianService {

    private final CustomerMeterInstallationRepository customerMeterInstallationRepository;
    private final TechnicianControllerMapping technicianControllerMapping;
    private final AreaRepository areaRepository;
    private final CommonService commonService;
    private final EntityManager entityManager;


    @Override
    public Page<AssignedMeterInstallationsResponseDto> getAllAssignedMeterInstallations(Users technician, int page, int size, String search) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<CustomerMeterInstallation> pendingInstallations = customerMeterInstallationRepository.findAllByInstallationStatusAndTechnician(MeterInstallationStatus.ASSIGNED, technician, pageRequest);

        return technicianControllerMapping.getAllAssignedInstallations(pendingInstallations);
    }

    @Override
    public MeterInstallationsDetailsResponseDto getMeterInstallationDetails(Long installationId, Users technician) {

        CustomerMeterInstallation meterInstallation = findMeterInstallationById(installationId);

        if(!technician.getUserId().equals(meterInstallation.getTechnician().getUserId())){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        return technicianControllerMapping.meterInstallationsDetailsResponse(meterInstallation);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public MeterInstallationStatusResponseDto meterInstallationStatus(Long installationId, MeterInstallationStatusRequestDto request, Users user) {

        CustomerMeterInstallation meterInstallation = findMeterInstallationById(installationId);
        Customer customer = meterInstallation.getCustomer().clone();
        Area area = areaRepository.findAreaByUser(user.getUserId());
        Tenant tenant = meterInstallation.getTenant().clone();
        Long customerId = customer.getCustomerId();
        Long meterId = meterInstallation.getMeterId();
        Long areaId = area.getAreaId();

        if(!area.getCrm().getUserId().equals(meterInstallation.getCrm().getUserId())){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        if(!meterInstallation.getInstallationStatus().equals(MeterInstallationStatus.ASSIGNED)){
            throw new InvalidRequestException(ExceptionMessages.INVALID_REQUEST);
        }

        meterInstallation.setInstallationStatus(MeterInstallationStatus.toValue(request.getStatus()));

        TenantContext.setCurrentTenant(tenant.getTenantSchemaName());
        commonService.activateCustomerMeter(customerId, meterId, areaId);

        TenantContext.setCurrentTenant("public");

        customerMeterInstallationRepository.save(meterInstallation);

        return technicianControllerMapping.meterInstallationStatusResponse(meterInstallation);
    }

    private CustomerMeterInstallation findMeterInstallationById(Long installationId){
        return customerMeterInstallationRepository.findById(installationId)
                .orElseThrow(() -> new NotFoundException(ExceptionMessages.INSTALLATION_DETAILS_NOT_FOUND));
    }

}
