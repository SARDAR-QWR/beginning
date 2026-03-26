import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import React from 'react'
import App from './App.jsx'
class Car extends React.Component{
    render(){
       return <h1>this is a book</h1>
    }
}
createRoot(document.getElementById('root')).render(
  <StrictMode>
    <Car />
  </StrictMode>
)
