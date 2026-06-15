/** 2.0 */
package com.example.baseplatform.service;

import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.domain.AiDroneAttributes;

/**
 * AI 属性生成服务接口。
 */
public interface AiAttributeService {

    /**
     * 根据表单生成 AI 扩展属性。
     *
     * @param form 无人机表单
     * @return AI 属性
     */
    AiDroneAttributes generateAttributes(DroneForm form);
}
