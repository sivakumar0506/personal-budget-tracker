import './Login.css'
import { Link, useNavigate } from 'react-router-dom'
import logo from '../assets/img193.png'
import { useState,useEffect } from 'react'
import axios from 'axios'
import Alert from '@mui/material/Alert';
import AlertTitle from '@mui/material/AlertTitle';
import Stack from '@mui/material/Stack';
import { useAuth } from '../context/AuthContext';
export const Signup = () => {
   const { login } = useAuth();
  const [form,setForm]=useState({name:"",email:"",password:"",confirmPassword:""})
  const [alertMsg,setAlertMsg]=useState("");
  const [alertType,setAlertType]=useState("");
  const navigate=useNavigate();
  const handleChange=(e)=>
  {
    setForm({...form,[e.target.name]:e.target.value})
  }

  useEffect(()=>
  {
    let timer;
    if(alertMsg)
    {
      timer=setTimeout(()=>
      {
        setAlertMsg("");
        setAlertType("");
      },1500)
    }

    return ()=>clearTimeout(timer)
  },[alertMsg])

  const handleForm=async(e)=>
  {
    e.preventDefault(); //handle page reloads
    if(!form.name||!form.email||!form.password||!form.confirmPassword)
    {
      setAlertMsg("please enter all field");
      setAlertType("info");
      return;
    }
    if(form.password!==form.confirmPassword)
    {
      setAlertMsg("password and confirm password doesn't match");
      setAlertType("warning");
      return;
    }
    
    try
    {
        const payload={
          username:form.name,
          email:form.email,
          passwordHash:form.password,
          role:"PRIMARY_USER"
        }
        const res = await axios.post(
        "http://localhost:8080/api/users/signup",
        payload,
        { withCredentials: true }
      );

        if(res.data.status === "Signup Success") {
        login(res.data.user, res.data.token); // store in AuthContext + localStorage
        navigate("/Dashboard");
      }
        setAlertMsg("signUp Successfull");
        setAlertType("success");

        console.log(res.data)

    }
    catch(error)
    {
      alert("signUp failed");
      console.error(error);
    }

  }
  return (
    <>
    <div className="login-container">
        <div className="image-container">
            <img src={logo} alt="" />
        </div>
        <div className="text-container">
          <h2>SIGNUP</h2>
            <form action="" onSubmit={handleForm}>
              <div className="input-group">
                <input type="text" placeholder='Username'  name='name' onChange={handleChange} />
              </div>
              <div className="input-group">
                <input type="email" placeholder='Email'  name='email' onChange={handleChange}/>
              </div>
               <div className="input-group">
                <input type="password" placeholder='Password'  name='password'onChange={handleChange}/>
              </div>
              <div className="input-group">
                <input type="password" placeholder='Confirm Password' name='confirmPassword'onChange={handleChange}/>
              </div>
              <button >Sign Up</button>
              <p>Already have an Account?<Link to={"/"} style={{textDecoration:"none"}}>Sign in</Link></p>
            </form>
            
        </div>
      </div>
          {alertMsg&&(
            <div className='alert-notification'>
              <Stack sx={{ width: '100%' }} spacing={2}>
              <Alert severity={alertType}>
                <AlertTitle>{alertType.toUpperCase()}</AlertTitle>
                {alertMsg}
              </Alert>
              </Stack>
          </div>
          )}
      <div className="background-shapes">
        <div className="rectangle rectangle-1"></div>
        <div className="rectangle rectangle-2"></div>
    </div>
    </>
  )
}
