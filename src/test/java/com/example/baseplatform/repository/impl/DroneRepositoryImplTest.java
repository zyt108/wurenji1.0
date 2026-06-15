/** 2.0 */
package com.example.baseplatform.repository.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.baseplatform.domain.Drone;
import com.example.baseplatform.repository.mapper.DroneMapper;

@ExtendWith(MockitoExtension.class)
class DroneRepositoryImplTest {

    @Mock
    private DroneMapper droneMapper;

    @InjectMocks
    private DroneRepositoryImpl droneRepository;

    @Test
    void should_delegate_find_by_id() {
        Drone drone = new Drone();
        when(droneMapper.findById(1L)).thenReturn(drone);

        assertEquals(drone, droneRepository.findById(1L));
    }

    @Test
    void should_delegate_find_active_by_code() {
        when(droneMapper.findActiveByCode("D-001")).thenReturn(null);
        assertNull(droneRepository.findActiveByCode("D-001"));
        verify(droneMapper).findActiveByCode("D-001");
    }

    @Test
    void should_delegate_insert_and_update() {
        Drone drone = new Drone();
        when(droneMapper.insert(drone)).thenReturn(1);
        when(droneMapper.update(drone)).thenReturn(1);

        assertEquals(1, droneRepository.insert(drone));
        assertEquals(1, droneRepository.update(drone));
    }

    @Test
    void should_delegate_soft_delete() {
        when(droneMapper.softDelete(1L)).thenReturn(1);
        assertEquals(1, droneRepository.softDelete(1L));
    }
}
