/** 2.0 */
package com.example.baseplatform.repository;

import java.util.List;

import com.example.baseplatform.domain.Drone;

/**
 * 无人机数据访问接口。
 */
public interface DroneRepository {

    /**
     * 按关键字查询无人机列表。
     *
     * @param keyword 关键字
     * @return 列表
     */
    List<Drone> findByKeyword(String keyword);

    /**
     * 按 ID 查询。
     *
     * @param id 主键
     * @return 实体或 null
     */
    Drone findById(Long id);

    /**
     * 按编号查询未删除记录。
     *
     * @param uavCode 编号
     * @return 实体或 null
     */
    Drone findActiveByCode(String uavCode);

    /**
     * 新增无人机。
     *
     * @param drone 实体
     * @return 影响行数
     */
    int insert(Drone drone);

    /**
     * 更新无人机。
     *
     * @param drone 实体
     * @return 影响行数
     */
    int update(Drone drone);

    /**
     * 软删除无人机。
     *
     * @param id 主键
     * @return 影响行数
     */
    int softDelete(Long id);
}
