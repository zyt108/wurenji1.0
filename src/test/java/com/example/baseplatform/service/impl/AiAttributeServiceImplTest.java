/** 2.0 */
package com.example.baseplatform.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.example.baseplatform.domain.AiDroneAttributes;
import com.example.baseplatform.domain.DroneForm;

class AiAttributeServiceImplTest {

    @Test
    void should_return_low_risk_when_payload_small() {
        AiAttributeServiceImpl service = new AiAttributeServiceImpl("");
        DroneForm form = new DroneForm();
        form.setManufacturer("DJI");
        form.setModel("M1");
        form.setMaxPayload(new BigDecimal("5"));

        AiDroneAttributes attributes = service.generateAttributes(form);

        assertEquals("LOW", attributes.getRiskLevel());
    }

    @Test
    void should_return_medium_risk_when_payload_medium() {
        AiAttributeServiceImpl service = new AiAttributeServiceImpl("");
        DroneForm form = new DroneForm();
        form.setManufacturer("DJI");
        form.setModel("M1");
        form.setMaxPayload(new BigDecimal("15"));

        AiDroneAttributes attributes = service.generateAttributes(form);

        assertEquals("MEDIUM", attributes.getRiskLevel());
    }

    @Test
    void should_return_high_risk_when_payload_large() {
        AiAttributeServiceImpl service = new AiAttributeServiceImpl("");
        DroneForm form = new DroneForm();
        form.setManufacturer("DJI");
        form.setModel("M2");
        form.setMaxPayload(new BigDecimal("25"));

        AiDroneAttributes attributes = service.generateAttributes(form);

        assertEquals("HIGH", attributes.getRiskLevel());
    }

    @Test
    void should_use_smart_mode_when_api_key_present() {
        AiAttributeServiceImpl service = new AiAttributeServiceImpl("test-key");
        DroneForm form = new DroneForm();
        form.setManufacturer("DJI");
        form.setModel("M3");
        form.setMaxPayload(new BigDecimal("5"));

        AiDroneAttributes attributes = service.generateAttributes(form);

        assertEquals(true, attributes.getMaintenanceAdvice().contains("智能分析"));
    }
}
