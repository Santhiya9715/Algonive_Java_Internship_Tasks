import { useEffect, useState } from "react";
import API from "../services/api";

function RoomList() {
  const [rooms, setRooms] = useState([]);

  useEffect(() => {
    API.get("/rooms")
      .then(res => setRooms(res.data))
      .catch(err => console.error("API Error:", err));
  }, []);

  return (
    <div style={{ padding: "30px" }}>
      <h2>Available Rooms</h2>

      {rooms.length === 0 ? (
        <p>No rooms available</p>
      ) : (
        rooms.map(room => (
          <div
            key={room.id}
            style={{
              border: "1px solid #ccc",
              padding: "15px",
              marginBottom: "10px",
              borderRadius: "8px"
            }}
          >
            <h4>{room.roomType}</h4>
            <p>Price: ₹{room.price}</p>
            <p>Status: {room.available ? "Available" : "Booked"}</p>
          </div>
        ))
      )}
    </div>
  );
}

export default RoomList;

