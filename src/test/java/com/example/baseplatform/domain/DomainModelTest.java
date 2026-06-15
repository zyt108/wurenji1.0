/** 2.0 */
package com.example.baseplatform.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

class DomainModelTest {

    @Test
    void should_hold_drone_fields() {
        Drone drone = new Drone();
        LocalDateTime now = LocalDateTime.now();
        drone.setId(1L);
        drone.setUavCode("D-001");
        drone.setModel("M1");
        drone.setManufacturer("DJI");
        drone.setMaxPayload(new BigDecimal("5"));
        drone.setMaxAltitude(new BigDecimal("120"));
        drone.setMaxFlightTime(30);
        drone.setStatus("READY");
        drone.setRemark("note");
        drone.setAiGenerated("{}");
        drone.setDeleted(0);
        drone.setCreateTime(now);
        drone.setUpdateTime(now);

        assertEquals("D-001", drone.getUavCode());
        assertEquals(now, drone.getCreateTime());
    }

    @Test
    void should_hold_form_fields() {
        DroneForm form = new DroneForm();
        form.setId(2L);
        form.setUavCode("D-002");
        form.setModel("M2");
        form.setManufacturer("DJI");
        form.setMaxPayload(new BigDecimal("8"));
        form.setMaxAltitude(new BigDecimal("100"));
        form.setMaxFlightTime(40);
        form.setStatus("READY");
        form.setRemark("r");

        assertEquals("M2", form.getModel());
    }

    @Test
    void should_hold_ai_attributes() {
        AiDroneAttributes ai = new AiDroneAttributes();
        ai.setTags("tag");
        ai.setRiskLevel("LOW");
        ai.setMaintenanceAdvice("ok");
        assertEquals("tag", ai.getTags());
    }

    @Test
    void should_hold_list_item_fields() {
        DroneListItem item = new DroneListItem();
        item.setId(3L);
        item.setCode("D-003");
        item.setModel("M3");
        item.setManufacturer("DJI");
        item.setMaxPayload(new BigDecimal("6"));
        item.setMaxFlightMinutes(35);
        item.setStatus("READY");
        item.setAiTags("t");
        item.setAiRiskLevel("LOW");
        assertEquals("D-003", item.getCode());
    }
}
