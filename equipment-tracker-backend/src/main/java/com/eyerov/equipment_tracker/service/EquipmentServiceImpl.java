package com.eyerov.equipment_tracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.eyerov.equipment_tracker.bean.EquipmentBean;
import com.eyerov.equipment_tracker.dao.EquipmentDAOWrapper;

@Service
public class EquipmentServiceImpl implements EquipmentService{

	@Autowired
	private EquipmentDAOWrapper daoWrapper;
	
	@Autowired
    private SimpMessagingTemplate messagingTemplate;
	
	@Override
	public EquipmentBean createEquipment(EquipmentBean bean) {
		
		EquipmentBean resBean = daoWrapper.createEquipment(bean);
        messagingTemplate.convertAndSend("/topic/equipment-updates", resBean);   // NEW
        return resBean;
	}

	@Override
	public List<EquipmentBean> getAllEquipments() {
		
		return daoWrapper.getAllEquipments();
	}

	@Override
	public EquipmentBean getEquipmentById(Integer id) {
		
		return daoWrapper.getEquipmentById(id);
	}

	@Override
	public EquipmentBean updateEquipment(Integer id, EquipmentBean bean) {
		
		EquipmentBean resBean = daoWrapper.updateEquipment(id, bean);
        messagingTemplate.convertAndSend("/topic/equipment-updates", resBean);   // NEW
        return resBean;
	}

	@Override
	public void deleteEquipment(Integer id) {
		
		daoWrapper.deleteEquipment(id);
        messagingTemplate.convertAndSend("/topic/equipment-updates", "DELETED:" + id);
	}

}
