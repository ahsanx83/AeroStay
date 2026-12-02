import { useLocation, useNavigate } from 'react-router-dom';
import { useState } from 'react';
import { v4 as uuid } from 'uuid';
import toast from 'react-hot-toast';
import client, { apiErrorMessage } from '../api/client';
import { useAuth } from '../context/AuthContext';

export default function Book() {
  const { state } = useLocation();
  const navigate = useNavigate();
  const { user } = useAuth();
  const [idemKey] = useState(() => uuid());
  const [loading, setLoading] = useState(false);

  if (!state?.room) {
    return (
      <div className="card text-center">
        <p>No room selected.</p>
        <button className="btn mt-4" onClick={() => navigate('/search')}>Back to search</button>
      </div>
    );
  }

  const { room, form } = state;
  const [guestName, setGuestName] = useState(user?.fullName || '');
  const [guestEmail, setGuestEmail] = useState(user?.email || '');

  const nights = Math.max(
    1,
    Math.round((new Date(form.checkOut) - new Date(form.checkIn)) / 86400000),
  );
  const total = (Number(room.pricePerNight) * nights).toFixed(2);

  const onSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      // 1. Hold
      const { data: booking } = await client.post(
        '/bookings/hold',
        {
          roomId: room.id,
          guestName,
          guestEmail,
          checkIn: form.checkIn,
          checkOut: form.checkOut,
        },
        { headers: { 'Idempotency-Key': idemKey } },
      );

      // 2. Confirm
      const { data: confirmed } = await client.post(`/bookings/${booking.id}/confirm`);

      toast.success(`Booking confirmed! Ref: ${confirmed.reference}`);
      navigate(`/tickets/${confirmed.reference}`, { replace: true });
    } catch (err) {
      toast.error(apiErrorMessage(err));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="mx-auto max-w-xl">
      <div className="card">
        <h1 className="text-2xl font-bold">Complete your booking</h1>
        <div className="mt-4 rounded-md bg-slate-50 p-4 text-sm">
          <p className="font-semibold">{room.hotelName}</p>
          <p className="text-slate-500">{room.city} · {room.roomType}</p>
          <p className="mt-2">{form.checkIn} → {form.checkOut} · {nights} night(s)</p>
          <p className="mt-1 font-semibold text-brand">Total: ${total}</p>
        </div>
        <form onSubmit={onSubmit} className="mt-6 space-y-4">
          <div>
            <label className="text-sm font-semibold">Guest name</label>
            <input className="input mt-1" value={guestName} onChange={(e) => setGuestName(e.target.value)} required />
          </div>
          <div>
            <label className="text-sm font-semibold">Guest email</label>
            <input className="input mt-1" type="email" value={guestEmail} onChange={(e) => setGuestEmail(e.target.value)} required />
          </div>
          <button className="btn w-full" disabled={loading}>
            {loading ? 'Booking…' : `Confirm & pay $${total}`}
          </button>
        </form>
      </div>
    </div>
  );
}
