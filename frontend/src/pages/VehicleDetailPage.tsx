import { useQuery } from '@tanstack/react-query';
import { useParams, Link } from 'react-router-dom';
import { motion } from 'framer-motion';
import { vehicleApi } from '@/api/vehicle.api';
import { detectionApi } from '@/api/detection.api';
import PageHeader from '@/components/common/PageHeader';
import StatCard from '@/components/common/StatCard';
import StatusBadge from '@/components/common/StatusBadge';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import { formatDateTime, formatNumber, formatSpeed } from '@/utils/formatters';
import { VEHICLE_TYPES } from '@/utils/constants';

export default function VehicleDetailPage() {
  const { id } = useParams<{ id: string }>();
  const vehicleId = Number(id);

  const { data: vehicle, isLoading: vehicleLoading } = useQuery({
    queryKey: ['vehicle', vehicleId],
    queryFn: () => vehicleApi.getById(vehicleId),
    enabled: !!vehicleId,
  });

  const { data: detectionData, isLoading: detectionsLoading } = useQuery({
    queryKey: ['vehicle-detections', vehicleId],
    queryFn: () => detectionApi.getByVehicleId(vehicleId, 0, 20),
    enabled: !!vehicleId,
  });

  if (vehicleLoading) return <LoadingSpinner message="Loading vehicle details..." />;
  if (!vehicle) return <div className="text-red-500">Vehicle not found</div>;

  return (
    <div>
      <PageHeader
        title={vehicle.plateNumber || `Vehicle #${vehicle.id}`}
        subtitle={`${vehicle.brand} ${vehicle.model} · ${vehicle.color} · ${vehicle.type}`}
        actions={
          <Link to="/vehicles" className="px-4 py-2 text-sm font-medium text-gray-700 bg-gray-100 hover:bg-gray-200 dark:text-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 rounded-lg transition-colors">
            Back to Vehicles
          </Link>
        }
      />

      <div className="card-grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 mb-6">
        <StatCard title="Total Detections" value={formatNumber(vehicle.totalDetections)} subtitle="All time" color="primary" />
        <StatCard title="Confidence" value={vehicle.confidence ? `${(vehicle.confidence * 100).toFixed(1)}%` : '-'} subtitle="Average recognition" color="blue" />
        <StatCard title="Status" value={vehicle.isBlacklisted ? 'Blacklisted' : vehicle.isUnauthorized ? 'Unauthorized' : 'Active'} subtitle="Current status" color={vehicle.isBlacklisted ? 'red' : vehicle.isUnauthorized ? 'yellow' : 'green'} />
        <StatCard title="First Seen" value={formatDateTime(vehicle.firstSeenAt)} subtitle="Initial detection" color="green" />
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6 mb-6">
        {/* Vehicle Info */}
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Vehicle Information</h3>
          <div className="space-y-3">
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Plate Number</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.plateNumber || 'N/A'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Type</span>
              <StatusBadge status={vehicle.type} />
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Brand</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.brand || '-'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Model</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.model || '-'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Color</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.color || '-'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Year</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.year || '-'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">Country</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.country || '-'}</span>
            </div>
            <div className="flex justify-between text-sm">
              <span className="text-gray-500">State/Region</span>
              <span className="font-medium text-gray-900 dark:text-white">{vehicle.state || '-'}</span>
            </div>
          </div>
        </motion.div>

        {/* Vehicle Image */}
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card lg:col-span-2">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Vehicle Image</h3>
          {vehicle.imageUrl ? (
            <div className="bg-gray-100 dark:bg-gray-700 rounded-lg overflow-hidden">
              <img src={vehicle.imageUrl} alt={vehicle.plateNumber} className="w-full h-64 object-contain" />
            </div>
          ) : (
            <div className="bg-gray-50 dark:bg-gray-700/50 rounded-lg h-64 flex items-center justify-center">
              <div className="text-center text-gray-400">
                <svg className="w-16 h-16 mx-auto mb-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                </svg>
                <p className="text-sm">No image available</p>
              </div>
            </div>
          )}
        </motion.div>
      </div>

      {/* Detection History */}
      <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
        <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Detection History</h3>
        {detectionsLoading ? (
          <LoadingSpinner message="Loading detections..." />
        ) : !detectionData || detectionData.content.length === 0 ? (
          <div className="text-center py-8 text-gray-500">No detection records found for this vehicle.</div>
        ) : (
          <div className="overflow-x-auto">
            <table className="w-full">
              <thead>
                <tr className="bg-gray-50 dark:bg-gray-800/50">
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">ID</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Camera</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Speed</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Lane</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Direction</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Confidence</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Status</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Detected At</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                {detectionData.content.map((detection) => (
                  <motion.tr key={detection.id} initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
                    <td className="px-4 py-3 text-sm font-medium text-gray-900 dark:text-white">#{detection.id}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{detection.cameraName || `Cam #${detection.cameraId}`}</td>
                    <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{formatSpeed(detection.speed)}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{detection.lane || '-'}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{detection.direction || '-'}</td>
                    <td className="px-4 py-3">
                      <span className={`text-sm font-medium ${detection.confidence >= 0.9 ? 'text-green-600' : detection.confidence >= 0.7 ? 'text-yellow-600' : 'text-red-600'}`}>
                        {(detection.confidence * 100).toFixed(1)}%
                      </span>
                    </td>
                    <td className="px-4 py-3"><StatusBadge status={detection.status} /></td>
                    <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(detection.detectedAt)}</td>
                  </motion.tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </motion.div>
    </div>
  );
}
