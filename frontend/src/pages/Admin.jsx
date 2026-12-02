import { useEffect, useState } from 'react';
import client, { apiErrorMessage } from '../api/client';
import toast from 'react-hot-toast';

export default function Admin() {
  const [info, setInfo] = useState(null);

  useEffect(() => {
    client.get('/admin/ping')
      .then(({ data }) => setInfo(data))
      .catch((err) => toast.error(apiErrorMessage(err)));
  }, []);

  return (
    <div className="card">
      <h1 className="text-2xl font-bold">Admin dashboard</h1>
      <p className="mt-2 text-sm text-slate-500">This page is protected by the ADMIN role.</p>
      {info ? (
        <pre className="mt-4 rounded bg-slate-100 p-4 text-sm">{JSON.stringify(info, null, 2)}</pre>
      ) : (
        <p className="mt-4 text-sm">Loading…</p>
      )}
    </div>
  );
}
