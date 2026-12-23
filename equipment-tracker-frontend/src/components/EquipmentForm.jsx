import { useState } from "react";

function EquipmentForm({ onSave, editingEquipment }) {
  const [name, setName] = useState(
    editingEquipment ? editingEquipment.name : "",
  );
  const [type, setType] = useState(
    editingEquipment ? editingEquipment.type : "",
  );
  const [status, setStatus] = useState(
    editingEquipment ? editingEquipment.status : "ACTIVE",
  );

  const handleSubmit = (e) => {
    e.preventDefault();

    const equipment = { name, type, status };
    if (editingEquipment) {
      equipment.id = editingEquipment.id;
    }

    onSave(equipment);
  };

  return (
    <form onSubmit={handleSubmit} className="equipment-form">
      <input
        type="text"
        placeholder="Equipment Name"
        value={name}
        onChange={(e) => setName(e.target.value)}
        required
      />
      <input
        type="text"
        placeholder="Equipment Type"
        value={type}
        onChange={(e) => setType(e.target.value)}
        required
      />
      <select value={status} onChange={(e) => setStatus(e.target.value)}>
        <option value="ACTIVE">ACTIVE</option>
        <option value="MAINTENANCE">MAINTENANCE</option>
        <option value="OFFLINE">OFFLINE</option>
      </select>
      <button type="submit" className="btn-submit">
        {editingEquipment ? "Update" : "Add"} Equipment
      </button>
    </form>
  );
}

export default EquipmentForm;
