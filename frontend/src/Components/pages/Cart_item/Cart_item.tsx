import React, { useEffect, useState } from "react";
import InputLabel from "../../molecules/InputLabel/InputLabel";
import "./Cart_item.css";
import Label from "../../atoms/Label/Label";
import Button from "../../atoms/Button/Button";
import { useNavigate } from "react-router-dom";

type Item = {
  item_id: number;
  item_name: string;
  quantity: number;
};
const Cart_item = () => {
  const [quantity, setQuantity] = useState<number>(0);
  const [items, setItems] = useState<Item[]>([]);
  const [selectedItem_name, setSelectedItem_name] = useState<string | "">("");
  const [selectedItem_id,setSelectedItem_id]=useState<number>(0);
  const [selectedQuantity,setSelectedQuantity]=useState<number>(0);
  const navigate=useNavigate();

  useEffect(() => {
    const fetchItems = async () => {
      try {
        const response = await fetch(
          "http://localhost:8080/ShoppingSystem/add_item"
        );
        if (!response.ok) {
          throw new Error(`HTTP error! status: ${response.status}`);
        }
        const data = await response.json();
        setItems(data);
        console.log(data);
        
        
      } catch (error) {
        console.log(error);
      }
    };
    fetchItems();
    console.log(items);
  }, []);


   useEffect(() => {
    console.log("Items updated:", items); // ✅ Logs after setItems
  }, [items]);


  const postData=async()=>{
    const payload={
      item_id:selectedItem_id,
      cart_quantity:quantity

    }
    try{
      const response = await fetch("http://localhost:8080/ShoppingSystem/cart_item",{
        method:"POST",
        headers:{
          "Content-Type":"application/json",
        },
        body:JSON.stringify(payload)
      });
      if(response.ok){
        alert("saved successfull");

      }else{
        alert("error saving cart_item")
      }

    }catch(error){
      alert(error);
    }
  }

  const handlesubmit=(e:any)=>{
    e.preventDefault();
    postData();
    window.location.href="/Cart_item";
  }
  const handleNext=(e:any)=>{
    e.preventDefault();
    navigate("/Summery")
  }

  return (
    <div className="maindiv">
      <div className="main2div">
        <h2>Shopping Cart System</h2>
        <Label text="Select the Item" />
        <select
          className="select"
          id="Statement"
          onChange={(e) => {
            const selected=items.find(i=>i.item_name===e.target.value);
            setSelectedItem_name(e.target.value)
            setSelectedItem_id(selected ? selected.item_id : 0)
            setSelectedQuantity(selected? selected.quantity:0)
            console.log("SELECTED ITEM",e.target.value);
            console.log("selected item object",selected);

            if(selected)
            {
              console.log(selected.item_id);
              console.log(selected.quantity);
              
              
            }
            
          }}
        >
          <option value="">----SELECT AN ITEM-----</option>
          {items.map((item, index) => (
            <option key={`${item.item_id}-${index}`} value={item.item_name}>
              {item.item_name}
            </option>
          ))}
        </select>
        <InputLabel
          labelText={"How many Item's You want"}
          type="text"
          value={quantity?.toString() ?? ""}
          onChange={(e) => {
            setQuantity(Number(e.target.value))
             if (quantity>selectedQuantity){
              alert("stock not available")
             }   
             else{
              setQuantity(Number(e.target.value))
             }      
          }}
          placeholder={"4/5"}
          size="small"
        />
        <div className="button">
        <Button type="button" size="next" onClick={handlesubmit} children={"select other"}/>
        <Button type="button" size="next" onClick={handleNext} children={"submit"}/>
        </div>
      </div>
    </div>
  );
};

export default Cart_item;
