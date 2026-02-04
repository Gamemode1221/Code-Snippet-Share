import Link from 'next/link';

export default function Home() {
  return (
    <main className="flex min-h-screen flex-col items-center justify-center p-24 bg-gradient-to-br from-blue-500 to-purple-600 text-white">
      <h1 className="text-6xl font-bold mb-8">Community Server</h1>
      <p className="text-xl mb-12">Manage your subscriptions smart and easy.</p>

      <div className="flex gap-4">
        <Link href="/login" className="px-6 py-3 bg-white text-blue-600 rounded-lg font-semibold shadow hover:bg-gray-100 transition">
          Get Started
        </Link>
        <Link href="/dashboard" className="px-6 py-3 bg-transparent border-2 border-white rounded-lg font-semibold hover:bg-white/10 transition">
          Go to Dashboard
        </Link>
      </div>
    </main>
  );
}
