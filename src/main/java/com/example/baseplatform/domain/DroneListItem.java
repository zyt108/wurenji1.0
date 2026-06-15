/** 2.0 */
package com.example.baseplatform.domain;

import java.math.BigDecimal;

/**
 * API 列表项视图对象。
 */
public class DroneListItem {

    private Long id;
    private String code;
    private String model;
    private String manufacturer;
    private BigDecimal maxPayload;
    private Integer maxFlightMinutes;
    private String status;
    private String aiTags;
    private String aiRiskLevel;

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
     * 获取编号。
     *
     * @return 编号
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置编号。
     *
     * @param code 编号
     */
    public void setCode(String code) {
        this.code = code;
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
     * 获取最大载重。
     *
     * @return 最大载重
     */
    public BigDecimal getMaxPayload() {
        return maxPayload;
    }

    /**
     * 设置最大载重。
     *
     * @param maxPayload 最大载重
     */
    public void setMaxPayload(BigDecimal maxPayload) {
        this.maxPayload = maxPayload;
    }

    /**
     * 获取最大续航分钟数。
     *
     * @return 最大续航分钟数
     */
    public Integer getMaxFlightMinutes() {
        return maxFlightMinutes;
    }

    /**
     * 设置最大续航分钟数。
     *
     * @param maxFlightMinutes 最大续航分钟数
     */
    public void setMaxFlightMinutes(Integer maxFlightMinutes) {
        this.maxFlightMinutes = maxFlightMinutes;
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
     * 获取 AI 标签。
     *
     * @return AI 标签
     */
    public String getAiTags() {
        return aiTags;
    }

    /**
     * 设置 AI 标签。
     *
     * @param aiTags AI 标签
     */
    public void setAiTags(String aiTags) {
        this.aiTags = aiTags;
    }

    /**
     * 获取 AI 风险等级。
     *
     * @return AI 风险等级
     */
    public String getAiRiskLevel() {
        return aiRiskLevel;
    }

    /**
     * 设置 AI 风险等级。
     *
     * @param aiRiskLevel AI 风险等级
     */
    public void setAiRiskLevel(String aiRiskLevel) {
        this.aiRiskLevel = aiRiskLevel;
    }
}
