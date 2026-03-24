import AddClass from "./components/AddClass";
import AddRoom from "./components/AddRoom";
import AddSubject from "./components/AddSubject";
import AddTeacher from "./components/AddTeacher";
import Timetable from "./components/Timetable";

function App() {
  return (
    <div
      style={{
        padding: "20px",
        textAlign: "center",
        color: "white",
      }}
    >
      <h1>📅 Timetable Generator</h1>

      {/* 🔹 Add Data Sections */}
      <AddClass />
      <AddRoom />
      <AddSubject />
      <AddTeacher />

      {/* 🔹 Timetable Section (Generate Button + Table inside) */}
      <Timetable />
    </div>
  );
}

export default App;