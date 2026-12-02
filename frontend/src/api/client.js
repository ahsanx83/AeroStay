import axios from "axios";
import {
  getAccessToken,
  getRefreshToken,
  saveAuth,
  clearAuth,
} from "../context/tokenStore";

const client = axios.create({
  baseURL: "http://aeroxstay.vercel.app/api",
  headers: { "Content-Type": "application/json" },
});

// Attach access token
client.interceptors.request.use((config) => {
  const token = getAccessToken();
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

// Auto-refresh on 401 (once)
let refreshing = null;
client.interceptors.response.use(
  (r) => r,
  async (error) => {
    const original = error.config;
    if (
      error.response?.status === 401 &&
      !original._retried &&
      getRefreshToken() &&
      !original.url.includes("/auth/refresh")
    ) {
      original._retried = true;
      try {
        refreshing =
          refreshing ||
          client.post("/auth/refresh", { refreshToken: getRefreshToken() });
        const { data } = await refreshing;
        refreshing = null;
        saveAuth(data);
        original.headers.Authorization = `Bearer ${data.accessToken}`;
        return client(original);
      } catch (e) {
        refreshing = null;
        clearAuth();
        window.location.href = "/login";
      }
    }
    return Promise.reject(error);
  },
);

export const apiErrorMessage = (err) => {
  const data = err?.response?.data;
  if (data?.errors && typeof data.errors === "object") {
    const firstKey = Object.keys(data.errors)[0];
    if (firstKey) {
      const v = data.errors[firstKey];
      return Array.isArray(v) ? v[0] : String(v);
    }
  }
  if (typeof data?.error === "string") return data.error;
  if (typeof data?.message === "string") return data.message;
  if (typeof data === "string") return data;
  return err?.message || "Something went wrong";
};

export default client;
