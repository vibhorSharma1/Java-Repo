const btn=document.getElementById("signIn");

btn.addEventListener("click",async()=>{
    const email=document.getElementById("email").value;
    const password=document.getElementById("password").value;
    const response=await fetch("http://localhost:6565/Home",{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({email,password})
    });
    const data=await response.json();
    if(data.message==="success"){
        alert("Login Success");
        window.location.href="http://localhost:3000/home";
    }
    else{
        alert("Login Failed");
    }
});