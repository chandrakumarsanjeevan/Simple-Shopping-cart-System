import React from 'react';
import './Label.css'

type LabelProps={
     text:string;
}

const Label:React.FC<LabelProps> = ({text}) => {
  return (
    <div>
      <label className='label'>{text}</label>
    </div>
  );
}


export default Label;
