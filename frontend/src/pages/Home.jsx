import { Link } from 'react-router-dom';

export default function Home() {
  return (
    <section className="space-y-8">
      <div className="rounded-2xl bg-gradient-to-br from-brand to-brand-dark p-10 text-white">
        <h1 className="text-4xl font-bold">Find your perfect stay</h1>
        <p className="mt-3 max-w-xl text-brand-light">
          Book hotel rooms across the world with instant confirmation, secure payments, and a 15-minute hold.
        </p>
        <Link to="/search" className="mt-6 inline-block rounded-md bg-white px-6 py-3 font-semibold text-brand hover:bg-slate-100">
          Start searching →
        </Link>
      </div>
      {/* <div className="grid gap-4 sm:grid-cols-3">
        {[
          ['Instant hold', '15 minutes to complete your booking'],
          ['Secure auth', 'JWT + refresh tokens, BCrypt password hashing'],
          ['Concurrency-safe', 'Optimistic locking prevents double-booking'],
        ].map(([t, d]) => (
          <div key={t} className="card">
            <h3 className="font-semibold">{t}</h3>
            <p className="mt-1 text-sm text-slate-500">{d}</p>
          </div>
        ))}
      </div> */}
    </section>
  );
}
