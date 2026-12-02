import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { useAuth } from '../context/AuthContext';
import { apiErrorMessage } from '../api/client';

export default function Register() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ fullName: '', email: '', password: '' });
  const [loading, setLoading] = useState(false);

  const set = (k) => (e) => setForm((f) => ({ ...f, [k]: e.target.value }));

  const onSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await register(form);
      toast.success('Account created!');
      navigate('/');
    } catch (err) {
      toast.error(apiErrorMessage(err));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="mx-auto max-w-md">
      <div className="card">
        <h1 className="text-2xl font-bold">Create account</h1>
        <form onSubmit={onSubmit} className="mt-6 space-y-4">
          <div>
            <label className="text-sm font-semibold">Full name</label>
            <input className="input mt-1" value={form.fullName} onChange={set('fullName')} required />
          </div>
          <div>
            <label className="text-sm font-semibold">Email</label>
            <input className="input mt-1" type="email" value={form.email} onChange={set('email')} required />
          </div>
          <div>
            <label className="text-sm font-semibold">Password (min 8)</label>
            <input className="input mt-1" type="password" minLength={8} value={form.password} onChange={set('password')} required />
          </div>
          <button className="btn w-full" disabled={loading}>{loading ? 'Creating…' : 'Create account'}</button>
        </form>
        <p className="mt-4 text-center text-sm text-slate-500">
          Have an account? <Link to="/login" className="text-brand font-semibold">Sign in</Link>
        </p>
      </div>
    </div>
  );
}
