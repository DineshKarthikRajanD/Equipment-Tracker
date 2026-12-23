package com.eyerov.equipment_tracker.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.eyerov.equipment_tracker.bean.EquipmentBean;
import com.eyerov.equipment_tracker.entity.EquipmentEntity;

@Repository
public class EquipmentDAOWrapper {

	@Autowired
	private EquipmentDAO equipmentDAO;
	
	public EquipmentBean createEquipment(EquipmentBean bean) {
		
		if(bean == null) {
			throw new NullPointerException("The given Equipment Item is null");
		}
		EquipmentEntity entity = convertBeanToEntity(bean);
		EquipmentEntity savedEntity = equipmentDAO.save(entity);
		return convertEntityToBean(savedEntity);
		
	}
	
	public List<EquipmentBean> getAllEquipments(){
		
		List<EquipmentEntity> equipmentEntities = equipmentDAO.findAll();
		List<EquipmentBean> equipmentBeans = new ArrayList<>();
		for(EquipmentEntity entity : equipmentEntities) {
			if(entity != null) {
				EquipmentBean bean = convertEntityToBean(entity);
				if(bean != null) {
					equipmentBeans.add(bean);
				}
			}
		}
		return equipmentBeans;
	}
	
	public EquipmentBean getEquipmentById(Integer id) {
		
		EquipmentEntity equipmentEntity = equipmentDAO.findById(id).orElse(null);
		if(equipmentEntity != null) {
			return convertEntityToBean(equipmentEntity);
		}
		return null;
	}
	
	public EquipmentBean updateEquipment(Integer id, EquipmentBean bean) {
		
		EquipmentEntity equipmentEntity = equipmentDAO.findById(id).orElse(null);
		if(equipmentEntity != null) {
			bean.setId(id);
			EquipmentEntity entity = convertBeanToEntity(bean);
			EquipmentEntity savedEntity = equipmentDAO.save(entity);
			return convertEntityToBean(savedEntity);
		}
		return null;
	}
	
	public void deleteEquipment(Integer id) {
		
		EquipmentEntity equipmentEntity = equipmentDAO.findById(id).orElse(null);
		if(equipmentEntity != null) {
			equipmentDAO.deleteById(id);
		} else {
			throw new NullPointerException("The ID was not present");
		}
	}

	private EquipmentBean convertEntityToBean(EquipmentEntity entity) {
		
		EquipmentBean bean = new EquipmentBean();
		BeanUtils.copyProperties(entity, bean);
		return bean;
	}

	private EquipmentEntity convertBeanToEntity(EquipmentBean bean) {
		
		EquipmentEntity entity = new EquipmentEntity();
		BeanUtils.copyProperties(bean, entity);
		return entity;
	}
}
