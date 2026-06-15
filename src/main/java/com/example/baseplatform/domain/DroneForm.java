/** 2.0 */
package com.example.baseplatform.domain;

import java.math.BigDecimal;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;

/**
 * 无人机表单对象，用于 Thymeleaf 绑定与校验。
 */
public class DroneForm {

    private Long id;

    @NotBlank(message = "无人机编号不能为空")
    private String uavCode;

    @NotBlank(message = "型号不能为空")
    private String model;

    @NotBlank(message = "厂商不能为空")
    private String manufacturer;

    @NotNull(message = "最大载重不能为空")
    @PositiveOrZero(message = "最大载重不能为负数")
    private BigDecimal maxPayload;

    @PositiveOrZero(message = "最大飞行高度不能为负数")
    private BigDecimal maxAltitude;

    @NotNull(message = "最大续航不能为空")
    @PositiveOrZero(message = "最大续航不能为负数")
    private Integer maxFlightTime;

    @NotBlank(message = "状态不能为空")
    private String status;

    private String remark;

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
     * 获取最大飞行高度。
     *
     * @return 最大飞行高度
     */
    public BigDecimal getMaxAltitude() {
        return maxAltitude;
    }

    /**
     * 设置最大飞行高度。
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
}
