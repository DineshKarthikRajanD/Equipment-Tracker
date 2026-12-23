function EquipmentList({ equipmentList, onEdit, onDelete }) {
  return (
    <table className="equipment-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Type</th>
          <th>Status</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        {equipmentList.length === 0 ? (
          <tr>
            <td colSpan="5" className="empty-state">
              No equipment added yet.
            </td>
          </tr>
        ) : (
          equipmentList.map((item) => (
            <tr key={item.id}>
              <td>{item.id}</td>
              <td>{item.name}</td>
              <td>{item.type}</td>
              <td>
                <span className={`status-badge status-${item.status}`}>
                  {item.status}
                </span>
              </td>
              <td>
                <button className="btn-edit" onClick={() => onEdit(item)}>
                  Edit
                </button>
                <button
                  className="btn-delete"
                  onClick={() => onDelete(item.id)}
                >
                  Delete
                </button>
              </td>
            </tr>
          ))
        )}
      </tbody>
    </table>
  );
}

export default EquipmentList;
