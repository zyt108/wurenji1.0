/** 2.0 */
package com.example.baseplatform.service;

import java.util.List;

import com.example.baseplatform.domain.Drone;
import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.domain.DroneListItem;

/**
 * 无人机业务服务接口。
 */
public interface DroneService {

    /**
     * 查询无人机列表（页面/API）。
     *
     * @param keyword 关键字
     * @return 列表项
     */
    List<DroneListItem> listDrones(String keyword);

    /**
     * 查询实体列表（页面表格）。
     *
     * @param keyword 关键字
     * @return 实体列表
     */
    List<Drone> listDroneEntities(String keyword);

    /**
     * 按 ID 获取表单数据。
     *
     * @param id 主键
     * @return 表单
     */
    DroneForm getFormById(Long id);

    /**
     * 新增无人机。
     *
     * @param form 表单
     */
    void createDrone(DroneForm form);

    /**
     * 更新无人机。
     *
     * @param id   主键
     * @param form 表单
     */
    void updateDrone(Long id, DroneForm form);

    /**
     * 删除无人机。
     *
     * @param id 主键
     */
    void deleteDrone(Long id);
}
