import { useState } from "react";

function AddClass(){

  const [className,setClassName] = useState("")

  const addClass = () => {

    fetch("http://localhost:8080/class",{
      method:"POST",
      headers:{
        "Content-Type":"application/json"
      },
      body:JSON.stringify({
        className:className
      })
    })
    .then(()=> alert("Class Added"))

  }

  return(

    <div>

      <h2>Add Class</h2>

      <input
      placeholder="Class Name"
      onChange={(e)=>setClassName(e.target.value)}
      />

      <button onClick={addClass}>Add</button>

    </div>

  )

}

export default AddClass