/** 2.0 */
package com.example.baseplatform.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 无人机实体，对应表 t_uav。
 */
public class Drone {

    private Long id;
    private String uavCode;
    private String model;
    private String manufacturer;
    private BigDecimal maxPayload;
    private BigDecimal maxAltitude;
    private Integer maxFlightTime;
    private String status;
    private String remark;
    private String aiGenerated;
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    /**
     * 获取主键 ID。
     *
     * @return 主键 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置主键 ID。
     *
     * @param id 主键 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取无人机编号。
     *
     * @return 无人机编号
     */
    public String getUavCode() {
        return uavCode;
    }

    /**
     * 设置无人机编号。
     *
     * @param uavCode 无人机编号
     */
    public void setUavCode(String uavCode) {
        this.uavCode = uavCode;
    }

    /**
     * 获取型号。
     *
     * @return 型号
     */
    public String getModel() {
        return model;
    }

    /**
     * 设置型号。
     *
     * @param model 型号
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * 获取厂商。
     *
     * @return 厂商
     */
    public String getManufacturer() {
        return manufacturer;
    }

    /**
     * 设置厂商。
     *
     * @param manufacturer 厂商
     */
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    /**
     * 获取最大载重（kg）。
     *
     * @return 最大载重
     */
    public BigDecimal getMaxPayload() {
        return maxPayload;
    }

    /**
     * 设置最大载重（kg）。
     *
     * @param maxPayload 最大载重
     */
    public void setMaxPayload(BigDecimal maxPayload) {
        this.maxPayload = maxPayload;
    }

    /**
     * 获取最大飞行高度（m）。
     *
     * @return 最大飞行高度
     */
    public BigDecimal getMaxAltitude() {
        return maxAltitude;
    }

    /**
     * 设置最大飞行高度（m）。
     *
     * @param maxAltitude 最大飞行高度
     */
    public void setMaxAltitude(BigDecimal maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    /**
     * 获取最大续航时间（分钟）。
     *
     * @return 最大续航时间
     */
    public Integer getMaxFlightTime() {
        return maxFlightTime;
    }

    /**
     * 设置最大续航时间（分钟）。
     *
     * @param maxFlightTime 最大续航时间
     */
    public void setMaxFlightTime(Integer maxFlightTime) {
        this.maxFlightTime = maxFlightTime;
    }

    /**
     * 获取状态。
     *
     * @return 状态
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置状态。
     *
     * @param status 状态
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * 获取备注。
     *
     * @return 备注
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 设置备注。
     *
     * @param remark 备注
     */
    public void setRemark(String remark) {
        this.remark = remark;
    }

    /**
     * 获取 AI 生成属性 JSON。
     *
     * @return AI 属性 JSON
     */
    public String getAiGenerated() {
        return aiGenerated;
    }

    /**
     * 设置 AI 生成属性 JSON。
     *
     * @param aiGenerated AI 属性 JSON
     */
    public void setAiGenerated(String aiGenerated) {
        this.aiGenerated = aiGenerated;
    }

    /**
     * 获取软删除标记。
     *
     * @return 0 未删除，1 已删除
     */
    public Integer getDeleted() {
        return deleted;
    }

    /**
     * 设置软删除标记。
     *
     * @param deleted 软删除标记
     */
    public void setDeleted(Integer deleted) {
        this.deleted = deleted;
    }

    /**
     * 获取创建时间。
     *
     * @return 创建时间
     */
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    /**
     * 设置创建时间。
     *
     * @param createTime 创建时间
     */
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    /**
     * 获取更新时间。
     *
     * @return 更新时间
     */
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    /**
     * 设置更新时间。
     *
     * @param updateTime 更新时间
     */
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
