import { useState } from "react";

function AddSubject(){

  const [subjectName,setSubjectName] = useState("")

  const addSubject = () => {

    fetch("http://localhost:8080/subject",{
      method:"POST",
      headers:{
        "Content-Type":"application/json"
      },
      body:JSON.stringify({
        subjectName:subjectName
      })
    })
    .then(()=> alert("Subject Added"))

  }

  return(

    <div>

      <h2>Add Subject</h2>

      <input
      placeholder="Subject Name"
      onChange={(e)=>setSubjectName(e.target.value)}
      />

      <button onClick={addSubject}>Add</button>

    </div>

  )

}

export default AddSubject