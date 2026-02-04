'use client';

import {
    Chart as ChartJS,
    CategoryScale,
    LinearScale,
    BarElement,
    Title,
    Tooltip,
    Legend,
} from 'chart.js';
import { Bar } from 'react-chartjs-2';
import { useEffect, useState } from 'react';
import api from '@/lib/axios';

ChartJS.register(
    CategoryScale,
    LinearScale,
    BarElement,
    Title,
    Tooltip,
    Legend
);

export default function SubscriptionChart() {
    const [chartData, setChartData] = useState<any>(null);

    useEffect(() => {
        api.get('/stats/monthly')
            .then(res => {
                const data = res.data;
                const labels = data.map((d: any) => `Month ${d.month}`);
                const values = data.map((d: any) => d.totalCostKRW);

                setChartData({
                    labels,
                    datasets: [
                        {
                            label: 'Monthly Spending (KRW)',
                            data: values,
                            backgroundColor: 'rgba(53, 162, 235, 0.5)',
                        }
                    ]
                });
            })
            .catch(err => console.error(err));
    }, []);

    if (!chartData) return <div className="p-4 text-center">Loading Chart...</div>;

    const options = {
        responsive: true,
        plugins: {
            legend: {
                position: 'top' as const,
            },
            title: {
                display: true,
                text: 'Projected Subscription Costs',
            },
        },
    };

    return <Bar options={options} data={chartData} />;
}
