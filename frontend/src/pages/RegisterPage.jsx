import { useState } from 'react';
import api from '../services/api';

export default function RegisterPage() {
  const [form, setForm] = useState({ fullName: '', email: '', password: '' });

  const onSubmit = async (e) => {
    e.preventDefault();
    await api.post('/auth/register', form);
    alert('Registration successful');
  };

  return (
    <form onSubmit={onSubmit} className="form">
      <h2>Register</h2>
      <input placeholder="Full name" onChange={(e) => setForm({ ...form, fullName: e.target.value })} />
      <input placeholder="Email" type="email" onChange={(e) => setForm({ ...form, email: e.target.value })} />
      <input placeholder="Password" type="password" onChange={(e) => setForm({ ...form, password: e.target.value })} />
      <button className="btn" type="submit">Create account</button>
    </form>
  );
}
