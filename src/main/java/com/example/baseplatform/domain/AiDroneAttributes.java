/** 2.0 */
package com.example.baseplatform.domain;

/**
 * AI 生成的无人机扩展属性。
 */
public class AiDroneAttributes {

    private String tags;
    private String riskLevel;
    private String maintenanceAdvice;

    /**
     * 获取 AI 标签。
     *
     * @return AI 标签
     */
    public String getTags() {
        return tags;
    }

    /**
     * 设置 AI 标签。
     *
     * @param tags AI 标签
     */
    public void setTags(String tags) {
        this.tags = tags;
    }

    /**
     * 获取风险等级。
     *
     * @return 风险等级
     */
    public String getRiskLevel() {
        return riskLevel;
    }

    /**
     * 设置风险等级。
     *
     * @param riskLevel 风险等级
     */
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    /**
     * 获取维护建议。
     *
     * @return 维护建议
     */
    public String getMaintenanceAdvice() {
        return maintenanceAdvice;
    }

    /**
     * 设置维护建议。
     *
     * @param maintenanceAdvice 维护建议
     */
    public void setMaintenanceAdvice(String maintenanceAdvice) {
        this.maintenanceAdvice = maintenanceAdvice;
    }
}
