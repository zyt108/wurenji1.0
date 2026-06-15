/** 2.0 */
package com.example.baseplatform.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.baseplatform.domain.AiDroneAttributes;
import com.example.baseplatform.domain.Drone;
import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.exception.BusinessException;
import com.example.baseplatform.repository.DroneRepository;
import com.example.baseplatform.service.AiAttributeService;

@ExtendWith(MockitoExtension.class)
class DroneServiceImplTest {

    @Mock
    private DroneRepository droneRepository;

    @Mock
    private AiAttributeService aiAttributeService;

    private DroneServiceImpl droneService;

    @BeforeEach
    void setUp() {
        droneService = new DroneServiceImpl(droneRepository, aiAttributeService, new ObjectMapper());
    }

    @Test
    void should_list_entities_when_keyword_blank() {
        when(droneRepository.findByKeyword(null)).thenReturn(java.util.Collections.emptyList());
        assertEquals(0, droneService.listDroneEntities("").size());
    }

    @Test
    void should_get_form_when_drone_exists() {
        when(droneRepository.findById(1L)).thenReturn(buildDrone(1L, "D-100"));
        assertEquals("D-100", droneService.getFormById(1L).getUavCode());
    }

    @Test
    void should_throw_when_update_missing_drone() {
        DroneForm form = buildForm("D-010");
        when(droneRepository.findById(8L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> droneService.updateDrone(8L, form));
    }

    @Test
    void should_throw_when_update_duplicate_code() {
        DroneForm form = buildForm("D-011");
        when(droneRepository.findById(1L)).thenReturn(buildDrone(1L, "D-010"));
        when(droneRepository.findActiveByCode("D-011")).thenReturn(buildDrone(2L, "D-011"));
        assertThrows(BusinessException.class, () -> droneService.updateDrone(1L, form));
        verify(droneRepository, never()).update(any(Drone.class));
    }

    @Test
    void should_parse_ai_json_when_valid() {
        Drone drone = buildDrone(1L, "D-001");
        drone.setAiGenerated("{\"tags\":\"巡检\",\"riskLevel\":\"LOW\",\"maintenanceAdvice\":\"ok\"}");
        when(droneRepository.findByKeyword(null)).thenReturn(java.util.Collections.singletonList(drone));

        assertEquals("巡检", droneService.listDrones(null).get(0).getAiTags());
    }

    @Test
    void should_fallback_when_ai_json_invalid() {
        Drone drone = buildDrone(1L, "D-001");
        drone.setAiGenerated("not-json");
        when(droneRepository.findByKeyword(null)).thenReturn(java.util.Collections.singletonList(drone));

        assertEquals("", droneService.listDrones(null).get(0).getAiTags());
    }

    @Test
    void should_create_drone_when_code_unique() {
        DroneForm form = buildForm("D-002");
        AiDroneAttributes ai = new AiDroneAttributes();
        ai.setTags("tag");
        ai.setRiskLevel("LOW");
        when(droneRepository.findActiveByCode("D-002")).thenReturn(null);
        when(aiAttributeService.generateAttributes(form)).thenReturn(ai);

        droneService.createDrone(form);

        verify(droneRepository).insert(any(Drone.class));
    }

    @Test
    void should_throw_when_create_duplicate_code() {
        DroneForm form = buildForm("D-001");
        when(droneRepository.findActiveByCode("D-001")).thenReturn(buildDrone(1L, "D-001"));

        assertThrows(BusinessException.class, () -> droneService.createDrone(form));
        verify(droneRepository, never()).insert(any(Drone.class));
    }

    @Test
    void should_update_drone_when_exists() {
        DroneForm form = buildForm("D-003");
        AiDroneAttributes ai = new AiDroneAttributes();
        ai.setTags("tag");
        ai.setRiskLevel("LOW");
        when(droneRepository.findById(1L)).thenReturn(buildDrone(1L, "D-003"));
        when(droneRepository.findActiveByCode("D-003")).thenReturn(buildDrone(1L, "D-003"));
        when(aiAttributeService.generateAttributes(form)).thenReturn(ai);

        droneService.updateDrone(1L, form);

        verify(droneRepository).update(any(Drone.class));
    }

    @Test
    void should_delete_drone_when_exists() {
        when(droneRepository.findById(1L)).thenReturn(buildDrone(1L, "D-001"));

        droneService.deleteDrone(1L);

        verify(droneRepository).softDelete(1L);
    }

    @Test
    void should_throw_when_delete_missing_drone() {
        when(droneRepository.findById(1L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> droneService.deleteDrone(1L));
    }

    private DroneForm buildForm(String code) {
        DroneForm form = new DroneForm();
        form.setUavCode(code);
        form.setModel("M1");
        form.setManufacturer("DJI");
        form.setMaxPayload(new BigDecimal("5"));
        form.setMaxFlightTime(30);
        form.setStatus("READY");
        return form;
    }

    private Drone buildDrone(Long id, String code) {
        Drone drone = new Drone();
        drone.setId(id);
        drone.setUavCode(code);
        drone.setModel("M1");
        drone.setManufacturer("DJI");
        drone.setMaxPayload(new BigDecimal("5"));
        drone.setMaxFlightTime(30);
        drone.setStatus("READY");
        drone.setAiGenerated("{\"tags\":\"t\",\"riskLevel\":\"LOW\"}");
        return drone;
    }
}
