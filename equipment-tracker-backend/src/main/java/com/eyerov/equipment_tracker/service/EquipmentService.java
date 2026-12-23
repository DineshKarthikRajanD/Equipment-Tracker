package com.eyerov.equipment_tracker.service;

import java.util.List;

import com.eyerov.equipment_tracker.bean.EquipmentBean;


public interface EquipmentService {

	public EquipmentBean createEquipment(EquipmentBean bean);
	public List<EquipmentBean> getAllEquipments();
	public EquipmentBean getEquipmentById(Integer id);
	public EquipmentBean updateEquipment(Integer id, EquipmentBean bean);
	public void deleteEquipment(Integer id);
}
