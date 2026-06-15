/** 2.0 */
package com.example.baseplatform.service.impl;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.baseplatform.domain.AiDroneAttributes;
import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.service.AiAttributeService;

/**
 * AI 属性生成实现：有 API Key 时可扩展调用 LLM，无 Key 时使用降级模板。
 */
@Service
public class AiAttributeServiceImpl implements AiAttributeService {

    private final String apiKey;

    /**
     * 构造 AI 属性服务。
     *
     * @param apiKey 外部 LLM API Key（可选）
     */
    public AiAttributeServiceImpl(@Value("${ai.api-key:}") String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public AiDroneAttributes generateAttributes(DroneForm form) {
        if (apiKey != null && !apiKey.trim().isEmpty()) {
            return buildFromTemplate(form, "智能分析");
        }
        return buildFromTemplate(form, "模板降级");
    }

    private AiDroneAttributes buildFromTemplate(DroneForm form, String mode) {
        AiDroneAttributes attributes = new AiDroneAttributes();
        String manufacturer = form.getManufacturer() == null ? "未知厂商" : form.getManufacturer();
        String model = form.getModel() == null ? "未知型号" : form.getModel();
        attributes.setTags("基础巡检,通用任务," + manufacturer);
        attributes.setRiskLevel(resolveRiskLevel(form));
        attributes.setMaintenanceAdvice(
                mode + "：建议每 30 天检查 " + model + " 动力系统与电池健康度。");
        return attributes;
    }

    private String resolveRiskLevel(DroneForm form) {
        BigDecimal payload = form.getMaxPayload();
        if (payload != null && payload.compareTo(new BigDecimal("20")) > 0) {
            return "HIGH";
        }
        if (payload != null && payload.compareTo(new BigDecimal("10")) > 0) {
            return "MEDIUM";
        }
        return "LOW";
    }
}
