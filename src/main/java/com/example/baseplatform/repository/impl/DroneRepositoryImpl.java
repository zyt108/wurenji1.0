/** 2.0 */
package com.example.baseplatform.repository.impl;

import java.util.List;

import com.example.baseplatform.domain.Drone;
import com.example.baseplatform.repository.DroneRepository;
import com.example.baseplatform.repository.mapper.DroneMapper;

import org.springframework.stereotype.Service;

/**
 * 无人机数据访问实现。
 */
@Service
public class DroneRepositoryImpl implements DroneRepository {

    private final DroneMapper droneMapper;

    /**
     * 构造仓储实现。
     *
     * @param droneMapper MyBatis Mapper
     */
    public DroneRepositoryImpl(DroneMapper droneMapper) {
        this.droneMapper = droneMapper;
    }

    @Override
    public List<Drone> findByKeyword(String keyword) {
        return droneMapper.findByKeyword(keyword);
    }

    @Override
    public Drone findById(Long id) {
        return droneMapper.findById(id);
    }

    @Override
    public Drone findActiveByCode(String uavCode) {
        return droneMapper.findActiveByCode(uavCode);
    }

    @Override
    public int insert(Drone drone) {
        return droneMapper.insert(drone);
    }

    @Override
    public int update(Drone drone) {
        return droneMapper.update(drone);
    }

    @Override
    public int softDelete(Long id) {
        return droneMapper.softDelete(id);
    }
}
