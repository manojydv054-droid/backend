import AddTeacher from "./components/AddTeacher";
import AddSubject from "./components/AddSubject";
import AddRoom from "./components/AddRoom";
import AddClass from "./components/AddClass";
import Timetable from "./components/Timetable";

function App() {

  const generateTimetable = () => {

    fetch("http://localhost:8080/generate-timetable",{
      method:"POST"
    })
    .then(()=> alert("Timetable Generated"))

  }

  return (
    <div style={{padding:"20px"}}>

      <h1>Automatic Timetable Generator</h1>

      <button onClick={generateTimetable}>
        Generate Timetable
      </button>

      <hr/>

      <AddTeacher/>
      <AddSubject/>
      <AddRoom/>
      <AddClass/>

      <hr/>

      <Timetable/>

    </div>
  )
}

export default App