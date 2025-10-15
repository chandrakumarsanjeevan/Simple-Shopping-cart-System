import React, { useState } from 'react';
import InputLabel from '../../molecules/InputLabel/InputLabel';
import './Add_item.css';
import Label from '../../atoms/Label/Label';
import Button from '../../atoms/Button/Button';
import { useNavigate } from 'react-router-dom';

const Add_item = () => {
  
  const [value,setValue]=useState("");
  const navigate=useNavigate();
  const [item_name,setItem_name]=useState("");
  const [quantity,setQuantity]=useState<number>(0);
  const [price,setPrice]=useState<number>(0);
  const [offer,setOffer]=useState(false);
  
  const fetchData= async ()=>{
   
     const payload={
      item_name:item_name,
      quantity:quantity.toString(),
      price:price,
      offer:offer
     }

     try{

      console.log("--------------------");
      
      const response = await fetch("http://localhost:8080/ShoppingSystem/add_item",{
        method:"POST",
        headers:{
          "Content-Type":"application/json",
        },
        body:JSON.stringify(payload)
        
      });
      
      
      if(response.ok){
        
        alert("saved successfull");
        window.location.href="/";
      }else{
        alert("Error saving details");
      }

     }catch(error){
      alert(error)
     }
  }
   

  const handleSubmit=(e:any)=>{
    e.preventDefault();
    fetchData();
  }

  const handleNext=(e:any)=>{
    e.preventDefault();
    navigate("/Cart_item")
  }

  



  return (
    <div className='main1'>
        <div className='main2'>
            <h2>Shopping Cart System</h2>
            <InputLabel labelText={"Enter the Item Name"} type='text' value={item_name?.toString()??""} onChange={(e)=>setItem_name(String(e.target.value))} placeholder={'Item Name'} size="small" min={0}/>
            <InputLabel labelText={"Enter the Item Quantity"} type='number' value={quantity?.toString()??""} onChange={(e)=>setQuantity(Number(e.target.value))} placeholder={'10/50'} size="small"/>
            <InputLabel labelText={"Enter the Price of Item "} type='number' value={price?.toString()??""} onChange={(e)=>setPrice(Number(e.target.value))} placeholder={'300/='}  size='small'/>
            <Label  text='Select the Offer Statement'/> 
            <select 
            className='select'
            id="Statement"
            value={offer? "true":"false"}
            onChange={(e)=>{ setOffer(e.target.value==="true"); 
              
             }}
            >
                <option value="true">Offer</option>
                <option value="false">Non Offer</option>
            </select>  
            <p>"{value} Item"</p>  
            <div className='button'>
            <div className="button1">
              <Button size='next' onClick={handleSubmit}>Add Item</Button>
            </div>
            <div className="button2">
            <Button size='next' onClick={handleNext}>Next</Button>   
            </div>
            </div>
        </div>     
    </div>
  );
}

export default Add_item;
