/** 2.0 */
package com.example.baseplatform;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class ApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void should_load_context_and_show_login_page() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("login"));
    }

    @Test
    void should_show_drones_page_when_authenticated_filter_disabled() throws Exception {
        mockMvc.perform(get("/drones"))
                .andExpect(status().isOk())
                .andExpect(view().name("drones/list"));
    }

    @Test
    void should_create_drone_and_show_list_after_redirect() throws Exception {
        mockMvc.perform(post("/drones")
                        .param("uavCode", "D-IT-001")
                        .param("model", "M300")
                        .param("manufacturer", "DJI")
                        .param("maxPayload", "10.5")
                        .param("maxFlightTime", "45")
                        .param("status", "READY"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/drones"));

        mockMvc.perform(get("/drones"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("D-IT-001")));
    }
}
