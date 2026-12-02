const ACCESS = 'hs_access';
const REFRESH = 'hs_refresh';
const USER = 'hs_user';

export const getAccessToken = () => localStorage.getItem(ACCESS);
export const getRefreshToken = () => localStorage.getItem(REFRESH);
export const getUser = () => {
  try { return JSON.parse(localStorage.getItem(USER) || 'null'); }
  catch { return null; }
};

export const saveAuth = (auth) => {
  if (auth.accessToken) localStorage.setItem(ACCESS, auth.accessToken);
  if (auth.refreshToken) localStorage.setItem(REFRESH, auth.refreshToken);
  if (auth.user) localStorage.setItem(USER, JSON.stringify(auth.user));
};

export const clearAuth = () => {
  localStorage.removeItem(ACCESS);
  localStorage.removeItem(REFRESH);
  localStorage.removeItem(USER);
};
