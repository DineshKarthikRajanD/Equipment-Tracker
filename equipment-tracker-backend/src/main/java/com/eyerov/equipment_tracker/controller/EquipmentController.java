package com.eyerov.equipment_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eyerov.equipment_tracker.bean.EquipmentBean;
import com.eyerov.equipment_tracker.service.EquipmentService;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin(origins = "*")
public class EquipmentController {
	
	@Autowired
	private EquipmentService equipmentService;

	@PostMapping
	public EquipmentBean createEquipment(@RequestBody EquipmentBean bean) {
		
		EquipmentBean resBean = equipmentService.createEquipment(bean);
		return resBean;
	}
	
	@GetMapping
	public List<EquipmentBean> getAllEquipment(){
		
		List<EquipmentBean> resList = equipmentService.getAllEquipments();
		return resList;
	}
	
	@GetMapping("/{id}")
	public EquipmentBean getEquipmentById(@PathVariable Integer id) {
		
		EquipmentBean resBean = equipmentService.getEquipmentById(id);
		return resBean;
	}
	
	@PutMapping("/{id}")
	public EquipmentBean updateEquipment(@PathVariable Integer id, @RequestBody EquipmentBean bean) {
		
		EquipmentBean resBean = equipmentService.updateEquipment(id, bean);
		return resBean;
	}
	
	@DeleteMapping("/{id}")
	public void deleteEquipment(@PathVariable Integer id) {
		
		equipmentService.deleteEquipment(id);
	}
}
