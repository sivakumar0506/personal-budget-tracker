
import { BrowserRouter, Routes, Route } from "react-router-dom";
import { Login } from './components/Login'
import {Signup} from './components/Signup'
import {Dashboard} from './components/Dashboard'
import {Transactions} from './components/Transactions'
import {Budgets} from './components/Budgets'
import {Goals} from './components/Goals'
import { Layout } from "./components/Layout"; 
import {Profile} from "./components/Profile"
export default function App() {
  return (
    <BrowserRouter>
      <Routes>
          <Route path='/' element={<Login/>}/>
          <Route path='/Signup' element ={<Signup/>}/>

           <Route element={<Layout />}>
            <Route path='/Dashboard' element ={<Dashboard/>}/>
            <Route path="/transactions" element={<Transactions />} />
            <Route path="/budgets" element={<Budgets />} />
            <Route path="/goals" element={<Goals />} />
            <Route path="/profile" element={<Profile />} />
          </Route>
      </Routes>
    </BrowserRouter>
  )
}
