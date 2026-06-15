/** 2.0 */
package com.example.baseplatform.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.math.BigDecimal;
import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.domain.DroneListItem;
import com.example.baseplatform.exception.BusinessException;
import com.example.baseplatform.service.DroneService;

@ExtendWith(MockitoExtension.class)
class DroneControllerTest {

    @Mock
    private DroneService droneService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(new DroneController(droneService))
                .setValidator(validator)
                .build();
    }

    @Test
    void should_return_list_page_when_get_drones() throws Exception {
        DroneListItem item = new DroneListItem();
        item.setId(1L);
        item.setCode("D-001");
        item.setStatus("READY");
        when(droneService.listDrones(null)).thenReturn(Collections.singletonList(item));

        mockMvc.perform(get("/drones"))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/list"));
    }

    @Test
    void should_return_api_list_when_get_drones_api() throws Exception {
        DroneListItem item = new DroneListItem();
        item.setId(1L);
        item.setCode("D-001");
        when(droneService.listDrones("DJI")).thenReturn(Collections.singletonList(item));

        mockMvc.perform(get("/drones/api").param("keyword", "DJI"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].code").value("D-001"));
    }

    @Test
    void should_redirect_after_create_when_form_valid() throws Exception {
        DroneForm form = buildValidForm();
        mockMvc.perform(post("/drones").flashAttr("droneForm", form))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drones"));
    }

    @Test
    void should_show_create_page_when_get_new() throws Exception {
        mockMvc.perform(get("/drones/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/create"));
    }

    @Test
    void should_show_edit_page_when_drone_exists() throws Exception {
        DroneForm form = new DroneForm();
        form.setId(1L);
        form.setUavCode("D-001");
        when(droneService.getFormById(1L)).thenReturn(form);

        mockMvc.perform(get("/drones/1/edit"))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/edit"));
    }

    @Test
    void should_return_bad_request_when_delete_missing() throws Exception {
        doThrow(new BusinessException("无人机不存在")).when(droneService).deleteDrone(1L);

        mockMvc.perform(delete("/drones/1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void should_redirect_after_update_when_valid() throws Exception {
        DroneForm form = buildValidForm();
        form.setId(1L);
        mockMvc.perform(post("/drones/1").flashAttr("droneForm", form))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drones"));
    }

    @Test
    void should_return_create_page_when_create_has_business_error() throws Exception {
        DroneForm form = buildValidForm();
        doThrow(new BusinessException("编号重复")).when(droneService).createDrone(any(DroneForm.class));

        mockMvc.perform(post("/drones").flashAttr("droneForm", form))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/create"));
    }

    @Test
    void should_return_edit_when_update_has_business_error() throws Exception {
        DroneForm form = buildValidForm();
        form.setId(1L);
        doThrow(new BusinessException("编号重复")).when(droneService).updateDrone(eq(1L), any(DroneForm.class));

        mockMvc.perform(post("/drones/1").flashAttr("droneForm", form))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/edit"));
    }

    @Test
    void should_delete_successfully() throws Exception {
        mockMvc.perform(delete("/drones/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    private DroneForm buildValidForm() {
        DroneForm form = new DroneForm();
        form.setUavCode("D-001");
        form.setModel("M1");
        form.setManufacturer("DJI");
        form.setMaxPayload(new BigDecimal("5"));
        form.setMaxFlightTime(30);
        form.setStatus("READY");
        return form;
    }
}
