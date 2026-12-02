import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import toast from "react-hot-toast";
import client, { apiErrorMessage } from "../api/client";

export default function Search() {
  const navigate = useNavigate();
  const today = new Date().toISOString().slice(0, 10);
  const tomorrow = new Date(Date.now() + 86400000).toISOString().slice(0, 10);
  const [form, setForm] = useState({
    city: "Dhaka",
    checkIn: today,
    checkOut: tomorrow,
    guests: 1,
  });
  const [loading, setLoading] = useState(false);
  const [rooms, setRooms] = useState(null);

  const set = (k) => (e) =>
    setForm((f) => ({
      ...f,
      [k]: k === "guests" ? Number(e.target.value) : e.target.value,
    }));

  const [cities, setCities] = useState([]);

  useEffect(() => {
    client
      .get("/rooms/cities")
      .then(({ data }) => setCities(data))
      .catch(() => setCities([]));
  }, []);

  const onSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      const { data } = await client.post("/rooms/search", form);
      setRooms(data);
      if (data.length === 0)
        toast("No rooms found for that city.", { icon: "🔍" });
    } catch (err) {
      toast.error(apiErrorMessage(err));
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="space-y-6">
      <div className="card">
        <h1 className="text-2xl font-bold">Find a room</h1>
        <form onSubmit={onSubmit} className="mt-4 grid gap-4 sm:grid-cols-5">
          <div className="sm:col-span-2">
            <label className="text-sm font-semibold">City</label>
            <select
              className="input mt-1"
              value={form.city}
              onChange={(e) => setForm((f) => ({ ...f, city: e.target.value }))}
            >
              <option value="">Select City</option>
              {cities.map((c) => (
                <option key={c} value={c}>
                  {c}
                </option>
              ))}
            </select>
          </div>
          <div>
            <label className="text-sm font-semibold">Check-in</label>
            <input
              className="input mt-1"
              type="date"
              value={form.checkIn}
              onChange={set("checkIn")}
              required
            />
          </div>
          <div>
            <label className="text-sm font-semibold">Check-out</label>
            <input
              className="input mt-1"
              type="date"
              value={form.checkOut}
              onChange={set("checkOut")}
              required
            />
          </div>
          <div>
            <label className="text-sm font-semibold">Guests</label>
            <input
              className="input mt-1"
              type="number"
              min={1}
              value={form.guests}
              onChange={set("guests")}
            />
          </div>
          <div className="sm:col-span-5">
            <button className="btn" disabled={loading}>
              {loading ? "Searching…" : "Search rooms"}
            </button>
          </div>
        </form>
      </div>

      {rooms && (
        <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
          {rooms.map((r) => (
            <div key={r.id} className="card">
              <h3 className="font-bold">{r.hotelName}</h3>
              <p className="text-sm text-slate-500">
                {r.city} · {r.roomType}
              </p>
              <p className="mt-3 text-lg font-semibold text-brand">
                ${r.pricePerNight}/night
              </p>
              <p className="text-xs text-slate-500">
                {r.availableRooms} rooms left
              </p>
              <button
                className="btn mt-4 w-full"
                onClick={() =>
                  navigate(`/book/${r.id}`, { state: { room: r, form } })
                }
              >
                Book now
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
