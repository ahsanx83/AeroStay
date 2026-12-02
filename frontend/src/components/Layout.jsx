import { Link, NavLink, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Layout({ children }) {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const onLogout = async () => {
    await logout();
    navigate('/login', { replace: true });
  };

  return (
    <div className="min-h-screen flex flex-col">
      <header className="border-b border-slate-200 bg-white">
        <div className="mx-auto flex max-w-6xl items-center justify-between px-4 py-3">
          <Link to="/" className="flex items-center gap-2 text-lg font-bold text-brand">
            🏨 <span>AeroStay</span>
          </Link>
          <nav className="flex items-center gap-4 text-sm">
            <NavLink to="/search" className={({isActive}) => isActive ? 'text-brand font-semibold' : 'text-slate-600'}>Search</NavLink>
            {user && (
              <NavLink to="/bookings" className={({isActive}) => isActive ? 'text-brand font-semibold' : 'text-slate-600'}>My Bookings</NavLink>
            )}
            {user?.role === 'ADMIN' && (
              <NavLink to="/admin" className={({isActive}) => isActive ? 'text-brand font-semibold' : 'text-slate-600'}>Admin</NavLink>
            )}
            {user ? (
              <div className="flex items-center gap-3">
                <span className="text-slate-500">Hi, {user.fullName?.split(' ')[0]}</span>
                <button onClick={onLogout} className="btn-outline">Sign out</button>
              </div>
            ) : (
              <>
                <NavLink to="/login" className={({isActive}) => isActive ? 'text-brand font-semibold' : 'text-slate-600'}>Sign in</NavLink>
                <Link to="/register" className="btn">Create account</Link>
              </>
            )}
          </nav>
        </div>
      </header>
      <main className="flex-1 mx-auto w-full max-w-6xl px-4 py-8">{children}</main>
      <footer className="border-t border-slate-200 bg-white py-4 text-center text-xs text-slate-500">
        © AeroStay — Hotel Booking
      </footer>
    </div>
  );
}
