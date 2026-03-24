import { useEffect, useState } from "react";

function Timetable(){

  const [data,setData] = useState([])

  const loadData = () => {

    fetch("http://localhost:8080/timetable")
    .then(res=>res.json())
    .then(data=>setData(data))

  }

  useEffect(()=>{
    loadData()
  },[])

  return(

    <div>

      <h2>Timetable</h2>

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

        {data.map(t=>(
          <tr key={t.id}>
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

    </div>

  )

}

export default Timetable