import { useState } from "react";

function Timetable() {
  const [timetable, setTimetable] = useState([]);

  // 🔥 Generate + Fetch Timetable
  const generateTimetable = async () => {
    try {
      console.log("Generating timetable...");

      // ✅ Step 1: Call correct backend API
      await fetch("http://localhost:8080/generate-timetable", {
        method: "POST",
      });

      console.log("Generated successfully");

      // ✅ Step 2: Fetch updated timetable
      const res = await fetch("http://localhost:8080/timetable");
      const data = await res.json();

      console.log("DATA:", data);

      setTimetable(data);
    } catch (error) {
      console.error("Error:", error);
      alert("Error generating timetable ❗");
    }
  };

  return (
    <div>
      <h2>Timetable</h2>

      {/* 🔥 Generate Button */}
      <button
        onClick={generateTimetable}
        style={{
          margin: "10px",
          padding: "10px 15px",
          backgroundColor: "#4CAF50",
          color: "white",
          border: "none",
          cursor: "pointer",
        }}
      >
        Generate Timetable
      </button>

      {/* 🔥 Show Table */}
      {timetable.length === 0 ? (
        <p>No timetable generated</p>
      ) : (
        <table border="1" cellPadding="10">
          <thead>
            <tr>
              <th>Class</th>
              <th>Subject</th>
              <th>Teacher</th>
              <th>Room</th>
              <th>Day</th>
              <th>Time</th>
            </tr>
          </thead>

          <tbody>
            {timetable.map((t, i) => (
              <tr key={i}>
                <td>{t.className}</td>
                <td>{t.subjectName}</td>
                <td>{t.teacherName}</td>
                <td>{t.roomName}</td>
                <td>{t.day}</td>
                <td>{t.timeSlot}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default Timetable;