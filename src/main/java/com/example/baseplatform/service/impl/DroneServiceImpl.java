/** 2.0 */
package com.example.baseplatform.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.example.baseplatform.domain.AiDroneAttributes;
import com.example.baseplatform.domain.Drone;
import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.domain.DroneListItem;
import com.example.baseplatform.exception.BusinessException;
import com.example.baseplatform.repository.DroneRepository;
import com.example.baseplatform.service.AiAttributeService;
import com.example.baseplatform.service.DroneService;

/**
 * 无人机业务服务实现。
 */
@Service
public class DroneServiceImpl implements DroneService {

    private final DroneRepository droneRepository;
    private final AiAttributeService aiAttributeService;
    private final ObjectMapper objectMapper;

    /**
     * 构造无人机服务。
     *
     * @param droneRepository    数据仓储
     * @param aiAttributeService   AI 属性服务
     * @param objectMapper         JSON 工具
     */
    public DroneServiceImpl(DroneRepository droneRepository,
                            AiAttributeService aiAttributeService,
                            ObjectMapper objectMapper) {
        this.droneRepository = droneRepository;
        this.aiAttributeService = aiAttributeService;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<DroneListItem> listDrones(String keyword) {
        List<DroneListItem> items = new ArrayList<>();
        for (Drone drone : listDroneEntities(keyword)) {
            items.add(toListItem(drone));
        }
        return items;
    }

    @Override
    public List<Drone> listDroneEntities(String keyword) {
        return droneRepository.findByKeyword(wrapKeyword(keyword));
    }

    @Override
    public DroneForm getFormById(Long id) {
        Drone drone = droneRepository.findById(id);
        if (drone == null) {
            throw new BusinessException("无人机不存在");
        }
        return toForm(drone);
    }

    @Override
    public void createDrone(DroneForm form) {
        Drone existing = droneRepository.findActiveByCode(form.getUavCode());
        if (existing != null) {
            throw new BusinessException("无人机编号已存在");
        }
        Drone drone = fromForm(form);
        drone.setAiGenerated(toAiJson(aiAttributeService.generateAttributes(form)));
        droneRepository.insert(drone);
    }

    @Override
    public void updateDrone(Long id, DroneForm form) {
        Drone existing = droneRepository.findById(id);
        if (existing == null) {
            throw new BusinessException("无人机不存在");
        }
        Drone sameCode = droneRepository.findActiveByCode(form.getUavCode());
        if (sameCode != null && !sameCode.getId().equals(id)) {
            throw new BusinessException("无人机编号已存在");
        }
        Drone drone = fromForm(form);
        drone.setId(id);
        drone.setAiGenerated(toAiJson(aiAttributeService.generateAttributes(form)));
        droneRepository.update(drone);
    }

    @Override
    public void deleteDrone(Long id) {
        Drone existing = droneRepository.findById(id);
        if (existing == null) {
            throw new BusinessException("无人机不存在");
        }
        droneRepository.softDelete(id);
    }

    private String wrapKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return null;
        }
        return "%" + keyword.trim() + "%";
    }

    private DroneListItem toListItem(Drone drone) {
        DroneListItem item = new DroneListItem();
        item.setId(drone.getId());
        item.setCode(drone.getUavCode());
        item.setModel(drone.getModel());
        item.setManufacturer(drone.getManufacturer());
        item.setMaxPayload(drone.getMaxPayload());
        item.setMaxFlightMinutes(drone.getMaxFlightTime());
        item.setStatus(drone.getStatus());
        AiDroneAttributes ai = parseAi(drone.getAiGenerated());
        item.setAiTags(ai.getTags());
        item.setAiRiskLevel(ai.getRiskLevel());
        return item;
    }

    private DroneForm toForm(Drone drone) {
        DroneForm form = new DroneForm();
        form.setId(drone.getId());
        form.setUavCode(drone.getUavCode());
        form.setModel(drone.getModel());
        form.setManufacturer(drone.getManufacturer());
        form.setMaxPayload(drone.getMaxPayload());
        form.setMaxAltitude(drone.getMaxAltitude());
        form.setMaxFlightTime(drone.getMaxFlightTime());
        form.setStatus(drone.getStatus());
        form.setRemark(drone.getRemark());
        return form;
    }

    private Drone fromForm(DroneForm form) {
        Drone drone = new Drone();
        drone.setUavCode(form.getUavCode());
        drone.setModel(form.getModel());
        drone.setManufacturer(form.getManufacturer());
        drone.setMaxPayload(form.getMaxPayload());
        drone.setMaxAltitude(form.getMaxAltitude());
        drone.setMaxFlightTime(form.getMaxFlightTime());
        drone.setStatus(form.getStatus());
        drone.setRemark(form.getRemark());
        return drone;
    }

    private String toAiJson(AiDroneAttributes attributes) {
        try {
            return objectMapper.writeValueAsString(attributes);
        }
        catch (JsonProcessingException ex) {
            return "{\"tags\":\"基础巡检\",\"riskLevel\":\"LOW\",\"maintenanceAdvice\":\"默认维护建议\"}";
        }
    }

    private AiDroneAttributes parseAi(String json) {
        if (json == null || json.trim().isEmpty()) {
            AiDroneAttributes empty = new AiDroneAttributes();
            empty.setTags("");
            empty.setRiskLevel("");
            return empty;
        }
        try {
            return objectMapper.readValue(json, AiDroneAttributes.class);
        }
        catch (JsonProcessingException ex) {
            AiDroneAttributes fallback = new AiDroneAttributes();
            fallback.setTags("");
            fallback.setRiskLevel("");
            fallback.setMaintenanceAdvice(json);
            return fallback;
        }
    }
}
