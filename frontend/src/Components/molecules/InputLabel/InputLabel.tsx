import React from 'react';
import Label from '../../atoms/Label/Label';
import Input from '../../atoms/Input/Input';
import './InputLabel.css'

type InputLabelProps={
    labelText:string;
    value:string;
    onChange:(e:React.ChangeEvent<HTMLInputElement>)=>void;
    placeholder:string;
    type?:"text"|"number"|"select";
    size?:"small"|"large";
    min?:number;

}

const InputLabel:React.FC<InputLabelProps> = ({labelText,value,onChange,placeholder,type,size,min=1}) => {
  return (
    <div className='inputlabel'>
      <Label text={labelText}/>
      <Input 
      value={value} 
      onChange={onChange} 
    
      placeholder={placeholder} 
      type={type} 
      size={size} >

      </Input>
    </div>
  );
}

export default InputLabel;
