import { createContext, useContext, useEffect, useState } from 'react';
import client from '../api/client';
import { saveAuth, clearAuth, getUser, getAccessToken, getRefreshToken } from './tokenStore';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(getUser());

  useEffect(() => setUser(getUser()), []);

  const login = async (email, password, admin = false) => {
    const url = admin ? '/auth/admin/login' : '/auth/login';
    const { data } = await client.post(url, { email, password });
    saveAuth(data);
    setUser(data.user);
    return data;
  };

  const register = async (payload) => {
    const { data } = await client.post('/auth/register', payload);
    saveAuth(data);
    setUser(data.user);
    return data;
  };

  const logout = async () => {
    const refreshToken = getRefreshToken();
    try {
      if (getAccessToken() && refreshToken) {
        await client.post('/auth/logout', { refreshToken });
      }
    } catch { /* ignore */ }
    clearAuth();
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
