package com.eyerov.equipment_tracker.bean;

import com.eyerov.equipment_tracker.entity.EquipmentEntity;

public class EquipmentBean {

	private Integer id;
	
	private String name;
	
	private String type;
	
	private EquipmentEntity.Status status;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public EquipmentEntity.Status getStatus() {
		return status;
	}

	public void setStatus(EquipmentEntity.Status status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "EquipmentBean [Id=" + id + ", name=" + name + ", type=" + type + ", status=" + status + "]";
	}
	
}
