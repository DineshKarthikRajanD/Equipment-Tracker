package com.eyerov.equipment_tracker.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eyerov.equipment_tracker.entity.EquipmentEntity;

public interface EquipmentDAO extends JpaRepository<EquipmentEntity, Integer>{

}
