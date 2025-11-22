import { Link,useNavigate } from 'react-router-dom'
import './Login.css'
import {useState} from 'react'
import logo from '../assets/img193.png'
import axios from 'axios'
import Alert from '@mui/material/Alert';
import AlertTitle from '@mui/material/AlertTitle';
import Stack from '@mui/material/Stack';
import { useAuth } from "../context/AuthContext";
export const Login = () => {
    const { login } = useAuth();
    const [form,setForm]=useState({email:"",password:""});
    const [alertMsg,setAlertMsg]=useState("");
    const [alertType,setAlertType]=useState("");

    const navigate=useNavigate();

    const handleChange=(e)=>
    {
        setForm({...form,[e.target.name]:e.target.value})
    }

    const handleLogin=async(e)=>
    {
        e.preventDefault();
        if(!form.email||!form.password)
        {
            setAlertMsg("Fill all the details")
            setAlertType("info")
            return;
        }
        
        try
        {
            const res=await axios.post("http://localhost:8080/api/users/login",{
                    email:form.email,
                    passwordHash:form.password
                })
            if(res.data.status==="Login Success")
            {
                 login(res.data.user, res.data.token);
                setAlertMsg("Login Successful")
                setAlertType("success")

                navigate("/Dashboard");
            }
            else if(res.data.status==="User not found")
            {
                setAlertMsg("User data not found, please SignUp")
                setAlertType("warning")

                return;
            }
            else if(res.data.status==="Invalid password")
            {
                setAlertMsg("Entered password is incorrect")
                setAlertType("warning")

                return;
            }
            else
            {
                console.log(res.data);
            }
        }
        catch(error)
        {
            setAlertMsg("Login failed")
            setAlertType("error")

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
            <h2>LOGIN</h2>
            <form action="" onSubmit={handleLogin}>
                <div className="input-group">
                    <input type="text" placeholder="Email" name="email" onChange={handleChange}/>
                </div>
                <div className="input-group">
                    <input type="password" placeholder='Password' name="password" onChange={handleChange}/>
                </div>
                <button>Sign In</button>

                <p>Don't have an Account?<Link to={"/Signup"} >SignUp</Link></p>
            </form>
        </div>
    </div>
    {alertMsg&&
    (
        <div className="alert-notification">
          <Stack sx={{ width: '100%' }} spacing={2}>
          <Alert severity={alertType}>
            <AlertTitle>{alertType.toUpperCase}</AlertTitle>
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
