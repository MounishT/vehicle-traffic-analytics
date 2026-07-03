import { useQuery } from '@tanstack/react-query';
import { motion } from 'framer-motion';
import { detectionApi } from '@/api/detection.api';
import PageHeader from '@/components/common/PageHeader';
import StatCard from '@/components/common/StatCard';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import EmptyState from '@/components/common/EmptyState';
import { usePagination } from '@/hooks/usePagination';
import { formatDateTime, formatNumber } from '@/utils/formatters';
import type { VehicleDetection } from '@/types/vehicle.types';

export default function PassengersPage() {
  const { page, size, setPage, setSize } = usePagination();

  const { data, isLoading } = useQuery({
    queryKey: ['passenger-detections', page, size],
    queryFn: () => detectionApi.getAll({ page, size, sortBy: 'detectedAt', sortDir: 'desc' }),
    refetchInterval: 30000,
  });

  const detectionsWithPassengers = data?.content.filter(
    (d: VehicleDetection) => d.passengerInfo && d.passengerInfo.count > 0
  ) || [];

  const totalPassengers = detectionsWithPassengers.reduce(
    (sum: number, d: VehicleDetection) => sum + (d.passengerInfo?.count || 0), 0
  );

  if (isLoading) return <LoadingSpinner message="Loading passenger data..." />;

  return (
    <div>
      <PageHeader
        title="Passenger Detection"
        subtitle="AI-detected passenger occupancy data from cameras"
      />

      <div className="card-grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 mb-6">
        <StatCard title="Total Passengers" value={formatNumber(totalPassengers)} subtitle="Detected across all cameras" color="primary" />
        <StatCard title="Detections w/ Passengers" value={formatNumber(detectionsWithPassengers.length)} subtitle="Vehicles with occupant data" color="blue" />
        <StatCard title="Avg. Occupancy" value={detectionsWithPassengers.length > 0 ? (totalPassengers / detectionsWithPassengers.length).toFixed(1) : '0'} subtitle="Average per vehicle" color="green" />
        <StatCard title="Seat Occupancy" value={detectionsWithPassengers.length > 0 ? `${((detectionsWithPassengers.reduce((s: number, d: VehicleDetection) => s + (d.passengerInfo?.seatOccupancy || 0), 0) / detectionsWithPassengers.length) * 100).toFixed(0)}%` : '0%'} subtitle="Seat fill rate" color="yellow" />
      </div>

      <div className="table-container">
        {!data || data.content.length === 0 ? (
          <EmptyState
            title="No passenger data available"
            description="Passenger detection data will appear here once vehicles are detected."
            icon={<svg className="w-12 h-12" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" /></svg>}
          />
        ) : (
          <>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="bg-gray-50 dark:bg-gray-800/50">
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Plate</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Vehicle Type</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Camera</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Total Occupants</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Driver</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Front</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Rear</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Seat Occupancy</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Detected At</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                  {data.content.map((detection: VehicleDetection) => (
                    <motion.tr key={detection.id} initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
                      <td className="px-4 py-3 text-sm font-medium text-gray-900 dark:text-white">{detection.plateNumber || 'N/A'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{detection.vehicleType || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">{detection.cameraName || `Cam #${detection.cameraId}`}</td>
                      <td className="px-4 py-3">
                        <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${
                          (detection.passengerInfo?.count || 0) > 3 ? 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400' : 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400'
                        }`}>
                          {detection.passengerInfo?.count || 0}
                        </span>
                      </td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{detection.passengerInfo?.driverCount ?? '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{detection.passengerInfo?.frontPassengerCount ?? '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{detection.passengerInfo?.rearPassengerCount ?? '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">
                        {detection.passengerInfo?.seatOccupancy != null
                          ? `${(detection.passengerInfo.seatOccupancy * 100).toFixed(0)}%`
                          : '-'}
                      </td>
                      <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(detection.detectedAt)}</td>
                    </motion.tr>
                  ))}
                </tbody>
              </table>
            </div>

            <div className="flex items-center justify-between px-4 py-3 border-t border-gray-200 dark:border-gray-700">
              <div className="flex items-center gap-2">
                <span className="text-sm text-gray-500">Rows per page:</span>
                <select value={size} onChange={(e) => setSize(Number(e.target.value))} className="px-2 py-1 rounded border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
                  <option value={10}>10</option>
                  <option value={25}>25</option>
                  <option value={50}>50</option>
                </select>
              </div>
              <div className="flex items-center gap-2 text-sm text-gray-500">
                <span>Page {page + 1} of {data?.totalPages || 1}</span>
                <button onClick={() => setPage(Math.max(0, page - 1))} disabled={page === 0} className="p-1 rounded hover:bg-gray-100 dark:hover:bg-gray-700 disabled:opacity-50">
                  <svg className="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" /></svg>
                </button>
                <button onClick={() => setPage(page + 1)} disabled={page + 1 >= (data?.totalPages || 1)} className="p-1 rounded hover:bg-gray-100 dark:hover:bg-gray-700 disabled:opacity-50">
                  <svg className="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" /></svg>
                </button>
              </div>
            </div>
          </>
        )}
      </div>
    </div>
  );
}
