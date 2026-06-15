/** 2.0 */
package com.example.baseplatform.repository.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.example.baseplatform.domain.Drone;

/**
 * 无人机 MyBatis Mapper。
 */
public interface DroneMapper {

    /**
     * 按关键字查询未删除的无人机列表。
     *
     * @param keyword 关键字（编号/型号/厂商）
     * @return 无人机列表
     */
    List<Drone> findByKeyword(@Param("keyword") String keyword);

    /**
     * 按 ID 查询未删除记录。
     *
     * @param id 主键
     * @return 无人机或 null
     */
    Drone findById(@Param("id") Long id);

    /**
     * 按编号查询未删除记录。
     *
     * @param uavCode 编号
     * @return 无人机或 null
     */
    Drone findActiveByCode(@Param("uavCode") String uavCode);

    /**
     * 插入无人机。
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
    int softDelete(@Param("id") Long id);
}
