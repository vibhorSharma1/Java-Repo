const e=require("express");
const path=require("path");
const app=e();

// This is the main route and root route
app.get("/",(req,res)=>{
    res.send("<h1>Hello User</h1>")
});
app.get("/login",(req,res)=>{
    res.sendFile(path.join(__dirname,"Login/login.html"));
});
app.get("/sigup",(req,res)=>{
    res.sendFile(path.join(__dirname,"./signUp.html"));
});
app.get("/Home",(req,res)=>{
    const email=req.body.email;
    const password=req.body.password;
    res.send("<h1>Welcome to Home Page</h1>");
    res.send("<h1>Email:"+email+"</h1>");
    res.send("<h1>Password:"+password+"</h1>");
});


app.listen(6565,()=>{
    console.log("Server is running on Port 6565");
})


