import React from 'react';
import './Button.css';

type ButtonProps={
    children:React.ReactNode;
    type?:"submit"|"button"|"reset",
    size?:"next"|"large",
    onClick?:(e:React.MouseEvent<HTMLButtonElement>)=>void;
    
}

const Button:React.FC<ButtonProps> = ({children,type="button",size,onClick}) => {
  return (
    <div>
      <button type={type} className={`btn ${size}`} onClick={onClick}>
        {children}
      </button>
    </div>
  );
}

export default Button;
