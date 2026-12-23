import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api/equipment";

export const getAllEquipment = () => {
  return axios.get(API_BASE_URL);
};

export const getEquipmentById = (id) => {
  return axios.get(`${API_BASE_URL}/${id}`);
};

export const createEquipment = (equipment) => {
  return axios.post(API_BASE_URL, equipment);
};

export const updateEquipment = (id, equipment) => {
  return axios.put(`${API_BASE_URL}/${id}`, equipment);
};

export const deleteEquipment = (id) => {
  return axios.delete(`${API_BASE_URL}/${id}`);
};
