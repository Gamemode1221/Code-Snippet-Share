'use client';

import { useEffect, useState } from 'react';
import api from '@/lib/axios';

export default function SubscriptionList() {
    const [subs, setSubs] = useState<any[]>([]);

    useEffect(() => {
        api.get('/subscriptions')
            .then(res => setSubs(res.data))
            .catch(err => console.error(err));
    }, []);

    return (
        <div className="bg-white shadow rounded-lg p-6">
            <h2 className="text-xl font-bold mb-4 text-gray-800">My Subscriptions</h2>
            <div className="overflow-x-auto">
                <table className="min-w-full divide-y divide-gray-200">
                    <thead>
                        <tr>
                            <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Service</th>
                            <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Cost</th>
                            <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Billing</th>
                            <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Next Date</th>
                        </tr>
                    </thead>
                    <tbody className="bg-white divide-y divide-gray-200">
                        {subs.map(sub => (
                            <tr key={sub.id}>
                                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">{sub.serviceName}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{sub.currency} {sub.cost}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{sub.billingCycle}</td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{sub.nextBillingDate}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
