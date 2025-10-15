import { useState } from "react";
import "./App.css";
import { BrowserRouter, Routes, Route, Router } from "react-router-dom";
import Add_item from "./Components/pages/Add_item/Add_item";
import Cart_item from "./Components/pages/Cart_item/Cart_item";
import Summery from "./Components/pages/Summery/Summery";

function App() {
  return (
    <BrowserRouter>
      <Routes>
          <Route path="/" element={<Add_item />} />  
          <Route path="/Cart_item" element={<Cart_item/>}/>
          <Route path="/Summery" element={<Summery/>}/>            
      </Routes>
    </BrowserRouter>
  );
}

export default App;


