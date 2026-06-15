/** 2.0 */
package com.example.baseplatform.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.baseplatform.common.ApiResponse;
import com.example.baseplatform.domain.DroneForm;
import com.example.baseplatform.domain.DroneListItem;
import com.example.baseplatform.exception.BusinessException;
import com.example.baseplatform.service.DroneService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 无人机管理控制器。
 */
@Controller
@RequestMapping("/drones")
@Tag(name = "无人机管理", description = "无人机 CRUD 与 AI 属性增强")
public class DroneController {

    private final DroneService droneService;

    /**
     * 构造控制器。
     *
     * @param droneService 无人机服务
     */
    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 无人机列表页。
     *
     * @param keyword 关键字
     * @param model   模型
     * @return 列表模板
     */
    @GetMapping
    @Operation(summary = "无人机列表页")
    public String listPage(@RequestParam(value = "keyword", required = false) String keyword,
                           Model model) {
        List<DroneListItem> drones = droneService.listDrones(keyword);
        model.addAttribute("drones", drones);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalCount", drones.size());
        model.addAttribute("readyCount", countByStatus(drones, "READY"));
        model.addAttribute("maintenanceCount", countByStatus(drones, "MAINTENANCE"));
        return "drones/list";
    }

    /**
     * 新增页。
     *
     * @param model 模型
     * @return 新增模板
     */
    @GetMapping("/new")
    @Operation(summary = "无人机新增页")
    public String createPage(Model model) {
        DroneForm form = new DroneForm();
        form.setStatus("READY");
        model.addAttribute("droneForm", form);
        return "drones/create";
    }

    /**
     * 编辑页。
     *
     * @param id    主键
     * @param model 模型
     * @return 编辑模板
     */
    @GetMapping("/{id}/edit")
    @Operation(summary = "无人机编辑页")
    public String editPage(@PathVariable("id") Long id, Model model) {
        try {
            DroneForm form = droneService.getFormById(id);
            model.addAttribute("droneForm", form);
            return "drones/edit";
        }
        catch (BusinessException ex) {
            model.addAttribute("formError", ex.getMessage());
            return "redirect:/drones";
        }
    }

    /**
     * 列表 API。
     *
     * @param keyword 关键字
     * @return JSON 列表
     */
    @GetMapping("/api")
    @ResponseBody
    @Operation(summary = "无人机列表 API")
    public ApiResponse<List<DroneListItem>> listApi(
            @RequestParam(value = "keyword", required = false) String keyword) {
        return ApiResponse.ok(droneService.listDrones(keyword));
    }

    /**
     * 新增无人机。
     *
     * @param droneForm 表单
     * @param bindingResult 校验结果
     * @param model 模型
     * @return 重定向或列表页
     */
    @PostMapping
    @Operation(summary = "新增无人机")
    public String create(@Valid @ModelAttribute("droneForm") DroneForm droneForm,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formError", "请检查表单输入");
            return "drones/create";
        }
        try {
            droneService.createDrone(droneForm);
            return "redirect:/drones";
        }
        catch (BusinessException ex) {
            model.addAttribute("formError", ex.getMessage());
            return "drones/create";
        }
    }

    /**
     * 更新无人机。
     *
     * @param id 主键
     * @param droneForm 表单
     * @param bindingResult 校验结果
     * @param model 模型
     * @return 重定向或编辑页
     */
    @PostMapping("/{id}")
    @Operation(summary = "更新无人机")
    public String update(@PathVariable("id") Long id,
                         @Valid @ModelAttribute("droneForm") DroneForm droneForm,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formError", "请检查表单输入");
            return "drones/edit";
        }
        try {
            droneService.updateDrone(id, droneForm);
            return "redirect:/drones";
        }
        catch (BusinessException ex) {
            model.addAttribute("formError", ex.getMessage());
            return "drones/edit";
        }
    }

    /**
     * 删除无人机。
     *
     * @param id 主键
     * @return JSON 响应
     */
    @DeleteMapping("/{id}")
    @ResponseBody
    @Operation(summary = "删除无人机")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") Long id) {
        try {
            droneService.deleteDrone(id);
            return ResponseEntity.ok(ApiResponse.ok(null));
        }
        catch (BusinessException ex) {
            return ResponseEntity.badRequest().body(ApiResponse.fail(ex.getMessage()));
        }
    }

    private int countByStatus(List<DroneListItem> drones, String status) {
        int count = 0;
        for (DroneListItem item : drones) {
            if (status.equals(item.getStatus())) {
                count++;
            }
        }
        return count;
    }
}
