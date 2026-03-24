import { useState } from "react";

function AddTeacher(){

  const [name,setName] = useState("")
  const [email,setEmail] = useState("")

  const addTeacher = () => {

    fetch("http://localhost:8080/teacher",{
      method:"POST",
      headers:{
        "Content-Type":"application/json"
      },
      body:JSON.stringify({
        name:name,
        email:email
      })
    })
    .then(()=> alert("Teacher Added"))

  }

  return(

    <div>

      <h2>Add Teacher</h2>

      <input
      placeholder="Teacher Name"
      onChange={(e)=>setName(e.target.value)}
      />

      <input
      placeholder="Email"
      onChange={(e)=>setEmail(e.target.value)}
      />

      <button onClick={addTeacher}>Add</button>

    </div>

  )

}

export default AddTeacher