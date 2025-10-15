import React,{useEffect, useState} from 'react';
import './Summery.css'
import Button from '../../atoms/Button/Button';

type Item={
  id:number,
  item_id:number,
  item_name:string,
  cart_quantity:number,
  offer_applied:boolean,
  charge_quantity:number;
  item_price:number,
  item_total:number,
}
type Billsummary={
 
  total_amount:number,
  total_discount:number,
  total_after_discount:number,
  tax:number,
  grand_total:number

}  

const Summery = () => {
  const[items,setItems]=useState<Item[]>([])
  const[bill,setBill]=useState<Billsummary|null>(null);
  const[showBill,setShowBill]=useState(false);

  useEffect(()=>{
       const fetchItems=async()=>{
        try{
          const response = await fetch(
            "http://localhost:8080/ShoppingSystem/calculate"
          );
          if(!response.ok){
            throw new Error(`HTTP error status`);
          }
          const data = await response.json();
          setItems(data.items);
          setBill({
            total_amount:data.total_amount,
            total_discount:data.total_discount,
            total_after_discount:data.total_after_discount,
            tax:data.tax,
            grand_total:data.grand_total
          })
          console.log(data);
        }catch(error){
          console.log(error);
          
        }
       };
       fetchItems();
       console.log(items);
       
  },[])
  
  return (
    <div>
    <div className='summaindiv'>
       <div className='summain2'>
        <h2>Summary table</h2>
           <table className="summary-table">
            <thead >
              <tr>
              <th>Item_Name</th>
              <th>Available Stock</th>
              <th>offer_Status</th>
              <th>Charge_Quantity</th>
              <th>Item_Price</th>
              <th>Item_Total</th>
              </tr>
            </thead>
            <tbody>
              {items.map((item,index)=>(
                   <tr key={`${item.item_id}-${index}`}>
                    <td>{item.item_name}</td>
                    <td>{item.cart_quantity}</td>
                    <td>{item.offer_applied ?"✅":"❌"}</td>
                    <td>{item.charge_quantity}</td>
                    <td>{item.item_price}</td>
                    <td>{item.item_total}</td>

                   </tr>
              ))}
              
            </tbody>
           </table>
           <Button type="button" size="next" onClick={()=>setShowBill(true)} children={"Genarate bill"}/>
       </div>
        
    </div>
    <div className='bill'>
    {showBill &&(
      <div className='summaindiv1'>
          <div className='bill-section'>
            <h2>Bill Details</h2>
            <table className='summary-table1'>
              <thead>
                <tr>
                  <th >Total Amount</th>
                  <th>{bill ? bill.total_amount : ''}</th>
                </tr>
                <tr>  
                  <th>Total Discount</th>
                  <th>{bill ? bill.total_discount : ''}</th>
                </tr>
                <tr>
                  <th>Total After Discount</th>
                  <th>{bill ? bill.total_after_discount : ''}</th>
                </tr>
                <tr>
                  <th>Tax</th>
                  <th>{bill ? bill.tax : ''}</th>
                </tr>
                <tr>
                  <th>Grand Total</th>
                  <th>{bill ? bill.grand_total : ''}</th>
                </tr>
              </thead>

            </table>
          </div>
           </div>
        )}

     </div> 
  </div>  
  );
}

export default Summery;
