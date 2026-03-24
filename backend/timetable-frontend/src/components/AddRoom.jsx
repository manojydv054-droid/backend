import { useState } from "react";

function AddRoom() {
  const [roomName, setRoomName] = useState("");
  const [capacity, setCapacity] = useState("");

  const addRoom = async () => {
    try {
      const response = await fetch("http://localhost:8080/room", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          roomName: roomName,
          capacity: capacity,
        }),
      });

      if (!response.ok) {
        throw new Error("Failed to add room");
      }

      const data = await response.json();
      console.log("RESPONSE:", data);

      alert("Room Added ✔️");

      setRoomName("");
      setCapacity("");
    } catch (error) {
      console.error("ERROR:", error);
      alert("Error adding room ❗");
    }
  };

  return (
    <div>
      <h2>Add Room</h2>

      <input
        type="text"
        placeholder="Room Name"
        value={roomName}
        onChange={(e) => setRoomName(e.target.value)}
      />

      <input
        type="number"
        placeholder="Capacity"
        value={capacity}
        onChange={(e) => setCapacity(e.target.value)}
      />

      <button onClick={addRoom}>Add</button>
    </div>
  );
}

export default AddRoom;