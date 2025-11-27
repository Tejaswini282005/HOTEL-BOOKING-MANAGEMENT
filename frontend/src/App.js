import React, {useState, useEffect} from 'react';
import axios from 'axios';
function App(){
  const [token, setToken] = useState(localStorage.getItem('token')||'');
  const [items, setItems] = useState([]);
  useEffect(()=>{
    if(token){
      axios.get('http://localhost:8080/api/items',{headers:{Authorization:`Bearer ${token}`}})
        .then(r=>setItems(r.data)).catch(e=>console.error(e));
    }
  },[token]);
  const login = async ()=>{
    const res = await axios.post('http://localhost:8080/auth/login',{username:'admin',password:'admin'}).catch(()=>null);
    if(res && res.data!='INVALID'){localStorage.setItem('token',res.data); setToken(res.data);} else alert('login failed');
  }
  return (
    <div style={{padding:20}}>
      <h2>Hotel Demo</h2>
      {!token ? <button onClick={login}>Login as demo admin</button> : <div>
        <h3>Items</h3>
        <ul>{items.map(i=> <li key={i.id}>{i.name} - {i.description}</li>)}</ul>
      </div>}
    </div>
  );
}
export default App;
