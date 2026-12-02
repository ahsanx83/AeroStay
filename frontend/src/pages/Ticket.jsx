import { useEffect, useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import client, { apiErrorMessage } from '../api/client';
import toast from 'react-hot-toast';

export default function Ticket() {
  const { reference } = useParams();
  const [booking, setBooking] = useState(null);

  useEffect(() => {
    client.get(`/bookings/reference/${reference}`)
      .then(({ data }) => setBooking(data))
      .catch((err) => toast.error(apiErrorMessage(err)));
  }, [reference]);

  if (!booking) return <div className="card">Loading…</div>;

  return (
    <div className="mx-auto max-w-2xl">
      <div className="rounded-t-2xl bg-brand p-6 text-white">
        <p className="text-sm opacity-80">Reservation confirmed</p>
        <h1 className="text-2xl font-bold">Booking reference</h1>
        <p className="mt-2 font-mono text-3xl tracking-widest">{booking.reference}</p>
      </div>
      <div className="card rounded-t-none">
        <div className="grid gap-4 sm:grid-cols-2">
          <div>
            <p className="text-xs text-slate-500">Hotel</p>
            <p className="font-semibold">{booking.hotelName}</p>
            <p className="text-sm text-slate-500">{booking.city} · {booking.roomType}</p>
          </div>
          <div>
            <p className="text-xs text-slate-500">Guest</p>
            <p className="font-semibold">{booking.guestName}</p>
            <p className="text-sm text-slate-500">{booking.guestEmail}</p>
          </div>
          <div>
            <p className="text-xs text-slate-500">Check-in</p>
            <p className="font-semibold">{booking.checkIn}</p>
          </div>
          <div>
            <p className="text-xs text-slate-500">Check-out</p>
            <p className="font-semibold">{booking.checkOut}</p>
          </div>
          <div>
            <p className="text-xs text-slate-500">Nights</p>
            <p className="font-semibold">{booking.nights}</p>
          </div>
          <div>
            <p className="text-xs text-slate-500">Total paid</p>
            <p className="font-semibold text-brand">${booking.totalPrice}</p>
          </div>
        </div>
        <div className="mt-6 flex gap-3">
          <button onClick={() => window.print()} className="btn-outline">Print</button>
          <Link to="/bookings" className="btn">View all bookings</Link>
        </div>
      </div>
    </div>
  );
}
