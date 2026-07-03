import { useQuery } from '@tanstack/react-query';
import { motion } from 'framer-motion';
import { dashboardApi } from '@/api/dashboard.api';
import PageHeader from '@/components/common/PageHeader';
import StatCard from '@/components/common/StatCard';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import { formatNumber, formatSpeed, formatPercentage } from '@/utils/formatters';
import { CHART_COLORS } from '@/utils/constants';
import {
  LineChart, Line, BarChart, Bar, PieChart, Pie, Cell,
  XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, Legend, AreaChart, Area,
} from 'recharts';

export default function AnalyticsPage() {
  const { data, isLoading, error } = useQuery({
    queryKey: ['analytics'],
    queryFn: dashboardApi.getStats,
    refetchInterval: 60000,
  });

  if (isLoading) return <LoadingSpinner message="Loading analytics..." />;
  if (error) return <div className="text-red-500">Failed to load analytics data</div>;
  if (!data) return null;

  return (
    <div>
      <PageHeader
        title="Analytics"
        subtitle="Deep insights into traffic patterns and vehicle data"
      />

      <div className="card-grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 mb-6">
        <StatCard title="Total Vehicles" value={formatNumber(data.vehicleStats.totalVehicles)} subtitle="All time" color="primary" />
        <StatCard title="Today's Count" value={formatNumber(data.vehicleStats.todayCount)} subtitle="Vehicles detected today" color="blue" />
        <StatCard title="Average Speed" value={formatSpeed(data.trafficStats.averageSpeed)} subtitle="Across all cameras" color="green" />
        <StatCard title="Detection Rate" value={formatPercentage(data.trafficStats.detectionRate || 0)} subtitle="Detection accuracy" color="yellow" />
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-6">
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Daily Traffic Trend</h3>
          <ResponsiveContainer width="100%" height={320}>
            <AreaChart data={data.dailyTraffic}>
              <defs>
                <linearGradient id="colorTraffic" x1="0" y1="0" x2="0" y2="1">
                  <stop offset="5%" stopColor="#6366f1" stopOpacity={0.3} />
                  <stop offset="95%" stopColor="#6366f1" stopOpacity={0} />
                </linearGradient>
              </defs>
              <CartesianGrid strokeDasharray="3 3" className="stroke-gray-200 dark:stroke-gray-700" />
              <XAxis dataKey="label" className="text-xs" />
              <YAxis className="text-xs" />
              <Tooltip />
              <Legend />
              <Area type="monotone" dataKey="value" stroke="#6366f1" fill="url(#colorTraffic)" strokeWidth={2} name="Vehicles" />
            </AreaChart>
          </ResponsiveContainer>
        </motion.div>

        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Vehicle Type Distribution</h3>
          <ResponsiveContainer width="100%" height={320}>
            <PieChart>
              <Pie data={data.vehicleTypeDistribution} dataKey="value" nameKey="label" cx="50%" cy="50%" outerRadius={110} label>
                {data.vehicleTypeDistribution.map((_: any, index: number) => (
                  <Cell key={index} fill={CHART_COLORS[index % CHART_COLORS.length]} />
                ))}
              </Pie>
              <Tooltip />
              <Legend />
            </PieChart>
          </ResponsiveContainer>
        </motion.div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6 mb-6">
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Hourly Traffic Distribution</h3>
          <ResponsiveContainer width="100%" height={320}>
            <BarChart data={data.hourlyTraffic || data.dailyTraffic}>
              <CartesianGrid strokeDasharray="3 3" className="stroke-gray-200 dark:stroke-gray-700" />
              <XAxis dataKey="label" className="text-xs" />
              <YAxis className="text-xs" />
              <Tooltip />
              <Legend />
              <Bar dataKey="value" fill="#6366f1" radius={[4, 4, 0, 0]} name="Vehicles" />
            </BarChart>
          </ResponsiveContainer>
        </motion.div>

        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Speed Distribution</h3>
          <ResponsiveContainer width="100%" height={320}>
            <BarChart data={data.speedDistribution || data.dailyTraffic}>
              <CartesianGrid strokeDasharray="3 3" className="stroke-gray-200 dark:stroke-gray-700" />
              <XAxis dataKey="label" className="text-xs" />
              <YAxis className="text-xs" />
              <Tooltip />
              <Legend />
              <Bar dataKey="value" fill="#22c55e" radius={[4, 4, 0, 0]} name="Vehicles" />
            </BarChart>
          </ResponsiveContainer>
        </motion.div>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Camera Performance</h3>
          <ResponsiveContainer width="100%" height={280}>
            <PieChart>
              <Pie data={data.cameraPerformance || [{ label: 'Active', value: data.cameraStats.activeCameras }, { label: 'Inactive', value: data.cameraStats.totalCameras - data.cameraStats.activeCameras }]} dataKey="value" nameKey="label" cx="50%" cy="50%" outerRadius={80} label>
                {[0, 1].map((i) => <Cell key={i} fill={i === 0 ? '#22c55e' : '#ef4444'} />)}
              </Pie>
              <Tooltip />
              <Legend />
            </PieChart>
          </ResponsiveContainer>
        </motion.div>

        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Weekly Comparison</h3>
          <ResponsiveContainer width="100%" height={280}>
            <LineChart data={data.weeklyComparison || data.dailyTraffic}>
              <CartesianGrid strokeDasharray="3 3" className="stroke-gray-200 dark:stroke-gray-700" />
              <XAxis dataKey="label" className="text-xs" />
              <YAxis className="text-xs" />
              <Tooltip />
              <Legend />
              <Line type="monotone" dataKey="current" stroke="#6366f1" strokeWidth={2} name="This Week" dot={false} />
              <Line type="monotone" dataKey="previous" stroke="#94a3b8" strokeWidth={2} name="Last Week" dot={false} strokeDasharray="4 4" />
            </LineChart>
          </ResponsiveContainer>
        </motion.div>

        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">System Uptime</h3>
          <div className="flex flex-col items-center justify-center h-[200px]">
            <div className="relative w-32 h-32">
              <svg className="w-full h-full transform -rotate-90" viewBox="0 0 36 36">
                <circle cx="18" cy="18" r="15.5" fill="none" stroke="currentColor" strokeWidth="3" className="text-gray-200 dark:text-gray-700" />
                <circle cx="18" cy="18" r="15.5" fill="none" stroke="#22c55e" strokeWidth="3" strokeDasharray={`${data.systemHealth.uptime || 99.9} 100`} className="stroke-green-500" strokeLinecap="round" />
              </svg>
              <div className="absolute inset-0 flex items-center justify-center">
                <span className="text-2xl font-bold text-green-600">{data.systemHealth.uptime || 99.9}%</span>
              </div>
            </div>
            <p className="text-sm text-gray-500 mt-4">System Uptime (Last 30 days)</p>
          </div>
        </motion.div>
      </div>
    </div>
  );
}
