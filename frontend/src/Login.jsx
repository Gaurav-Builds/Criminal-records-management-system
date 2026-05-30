import React, {useState} from 'react'
import axios from 'axios'

export default function Login(){
  const [username,setUsername] = useState('')
  const [password,setPassword] = useState('')
  const [message,setMessage] = useState(null)

  const submit = async (e) => {
    e.preventDefault()
    setMessage('')
    try{
      const res = await axios.post('http://localhost:8080/api/auth/login', {
        username, password
      })
      const { token, username: user, role } = res.data
      setMessage(`Success. token: ${token.slice(0,40)}... role:${role}`)
      // store token for future requests
      localStorage.setItem('cms_token', token)
    }catch(err){
      console.error(err)
      setMessage(err?.response?.data || 'Login failed')
    }
  }

  return (
    <form onSubmit={submit} style={{maxWidth:400}}>
      <div style={{marginBottom:10}}>
        <label>Username</label>
        <input value={username} onChange={e=>setUsername(e.target.value)} style={{width:'100%',padding:8}} />
      </div>
      <div style={{marginBottom:10}}>
        <label>Password</label>
        <input type="password" value={password} onChange={e=>setPassword(e.target.value)} style={{width:'100%',padding:8}} />
      </div>
      <div>
        <button type="submit" style={{padding:'8px 16px'}}>Log in</button>
      </div>
      {message && <div style={{marginTop:12}}>{message}</div>}
    </form>
  )
}
