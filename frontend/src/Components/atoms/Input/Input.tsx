import React from 'react';
import './Input.css';

type InputProps={
    value:string;
    placeholder:string;
    onChange:(e:React.ChangeEvent<HTMLInputElement>)=>void;
    type?:"text"|"number"|"select";
    size?:"small"| "large";
  

}
const Input:React.FC<InputProps> = ({value,onChange,placeholder,type,size}) => {
  return (
    <div>
      <input className={`input ${size}`}
      value={value} 
      onChange={onChange} 
      type={type} 
      placeholder={placeholder}></input>
    </div>
  );
}

export default Input;
