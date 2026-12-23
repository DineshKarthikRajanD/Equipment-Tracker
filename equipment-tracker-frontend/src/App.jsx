import { useState, useEffect } from "react";
import "./App.css";
import {
  getAllEquipment,
  createEquipment,
  updateEquipment,
  deleteEquipment,
} from "./services/api";
import { connectWebSocket, disconnectWebSocket } from "./services/websocket";
import EquipmentList from "./components/EquipmentList";
import EquipmentForm from "./components/EquipmentForm";

function App() {
  const [equipmentList, setEquipmentList] = useState([]);
  const [editingEquipment, setEditingEquipment] = useState(null);

  const loadEquipment = () => {
    getAllEquipment()
      .then((response) => setEquipmentList(response.data))
      .catch((error) => console.error("Error loading equipment:", error));
  };

  const handleWebSocketMessage = (messageBody) => {
    if (messageBody.startsWith("DELETED:")) {
      const deletedId = parseInt(messageBody.split(":")[1]);
      setEquipmentList((prevList) =>
        prevList.filter((item) => item.id !== deletedId),
      );
    } else {
      const updatedItem = JSON.parse(messageBody);
      setEquipmentList((prevList) => {
        const exists = prevList.some((item) => item.id === updatedItem.id);
        return exists
          ? prevList.map((item) =>
              item.id === updatedItem.id ? updatedItem : item,
            )
          : [...prevList, updatedItem];
      });
    }
  };

  useEffect(() => {
    loadEquipment();
    connectWebSocket((messageBody) => handleWebSocketMessage(messageBody));
    return () => disconnectWebSocket();
  }, []);

  const handleSave = (equipment) => {
    if (equipment.id) {
      updateEquipment(equipment.id, equipment).catch((err) =>
        console.error(err),
      );
    } else {
      createEquipment(equipment).catch((err) => console.error(err));
    }
    setEditingEquipment(null);
  };

  const handleDelete = (id) => {
    deleteEquipment(id).catch((err) => console.error(err));
  };

  const handleEdit = (equipment) => {
    setEditingEquipment(equipment);
  };

  return (
    <div className="app-container">
      <h1 className="app-title">🛠️ Equipment Tracker</h1>
      <EquipmentForm
        key={editingEquipment ? editingEquipment.id : "new"}
        onSave={handleSave}
        editingEquipment={editingEquipment}
      />
      <EquipmentList
        equipmentList={equipmentList}
        onEdit={handleEdit}
        onDelete={handleDelete}
      />
    </div>
  );
}

export default App;
