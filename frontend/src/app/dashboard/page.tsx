import SubscriptionChart from '@/components/SubscriptionChart';
import SubscriptionList from '@/components/SubscriptionList';

export default function DashboardPage() {
    return (
        <div className="min-h-screen bg-gray-50 p-8">
            <header className="mb-8">
                <h1 className="text-3xl font-bold text-gray-900">Financial Dashboard</h1>
                <p className="text-gray-600">Track your subscriptions and spending.</p>
            </header>

            <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
                <div className="bg-white p-6 rounded-lg shadow">
                    <SubscriptionChart />
                </div>
                <div>
                    <SubscriptionList />
                </div>
            </div>
        </div>
    );
}
