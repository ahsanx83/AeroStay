import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import toast from 'react-hot-toast';
import client, { apiErrorMessage } from '../api/client';

export default function MyBookings() {
  const [items, setItems] = useState(null);

  const load = () =>
    client.get('/bookings/my')
      .then(({ data }) => setItems(data))
      .catch((err) => toast.error(apiErrorMessage(err)));

  useEffect(() => { load(); }, []);

  const cancel = async (id) => {
    if (!confirm('Cancel this booking?')) return;
    try {
      await client.post(`/bookings/${id}/cancel`);
      toast.success('Booking cancelled');
      load();
    } catch (err) {
      toast.error(apiErrorMessage(err));
    }
  };

  if (!items) return <div className="card">Loading…</div>;

  if (items.length === 0) {
    return (
      <div className="card text-center">
        <h1 className="text-xl font-bold">No saved bookings yet</h1>
        <p className="mt-2 text-sm text-slate-500">Search for a room and complete a booking.</p>
        <Link to="/search" className="btn mt-4">Find a room</Link>
      </div>
    );
  }

  return (
    <div className="space-y-4">
      <h1 className="text-2xl font-bold">My bookings</h1>
      {items.map((b) => (
        <div key={b.id} className="card flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
          <div>
            <p className="font-semibold">{b.hotelName} — {b.roomType}</p>
            <p className="text-sm text-slate-500">
              {b.city} · {b.checkIn} → {b.checkOut} · {b.nights} night(s)
            </p>
            <p className="mt-1 text-xs">
              <span className={`inline-block rounded px-2 py-0.5 ${
                b.status === 'CONFIRMED' ? 'bg-green-100 text-green-800'
                : b.status === 'HELD' ? 'bg-yellow-100 text-yellow-800'
                : 'bg-red-100 text-red-600 font-semibold'
              }`}>{b.status}</span>
              <span className="ml-2 font-mono text-slate-500 font-medium text-sm">Ref: {b.reference}</span>
            </p>
          </div>
          <div className="text-right">
            <p className="font-semibold text-brand">${b.totalPrice}</p>
            <div className="mt-2 flex gap-2 justify-end">
              <Link to={`/tickets/${b.reference}`} className="btn-outline">View</Link>
              {(b.status === 'CONFIRMED' || b.status === 'HELD') && (
                <button onClick={() => cancel(b.id)} className="btn-outline text-red-600">Cancel</button>
              )}
            </div>
          </div>
        </div>
      ))}
    </div>
  );
}
