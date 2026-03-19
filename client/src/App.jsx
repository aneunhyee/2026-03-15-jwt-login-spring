import './App.css'
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Login from './pages/Login'
import { Home } from './pages/Home'
import { AuthInit } from './components/AuthInit'
import { useState } from 'react'

function App() {
  const [ready, setReady] = useState(false);

  return (
    <BrowserRouter>
      <AuthInit onReady={() => setReady(true)} />
      {ready && (
        <Routes>
          <Route path="/" element={<Login />} />
          <Route path="/home" element={<Home />} />
        </Routes>
      )}
    </BrowserRouter>
  )
}

export default App
