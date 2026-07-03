import { useQuery } from '@tanstack/react-query';
import { Link } from 'react-router-dom';
import { vehicleApi } from '@/api/vehicle.api';
import PageHeader from '@/components/common/PageHeader';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import StatusBadge from '@/components/common/StatusBadge';
import { usePagination } from '@/hooks/usePagination';
import { useDebounce } from '@/hooks/useDebounce';
import { formatDateTime } from '@/utils/formatters';
import { VEHICLE_TYPES } from '@/utils/constants';
import { useState } from 'react';
import { motion } from 'framer-motion';

export default function VehiclesPage() {
  const { page, size, sortBy, sortDir, search, setPage, setSize, setSearch } = usePagination();
  const [searchInput, setSearchInput] = useState('');
  const debouncedSearch = useDebounce(searchInput, 500);

  const { data, isLoading } = useQuery({
    queryKey: ['vehicles', page, size, sortBy, sortDir, debouncedSearch],
    queryFn: () => vehicleApi.getAll({ page, size, sortBy, sortDir, search: debouncedSearch }),
  });

  const handleSearch = (value: string) => {
    setSearchInput(value);
    setSearch(value);
  };

  return (
    <div>
      <PageHeader
        title="Vehicles"
        subtitle={`${data?.totalElements || 0} total vehicles in the system`}
        actions={
          <div className="flex gap-2">
            <select className="px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
              <option value="">All Types</option>
              {VEHICLE_TYPES.map((t) => <option key={t} value={t}>{t}</option>)}
            </select>
          </div>
        }
      />

      {/* Search */}
      <div className="filter-bar">
        <div className="relative flex-1 max-w-md">
          <input
            type="text"
            value={searchInput}
            onChange={(e) => handleSearch(e.target.value)}
            placeholder="Search by plate, brand, model, color..."
            className="w-full pl-10 pr-4 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm"
          />
          <svg className="absolute left-3 top-2.5 w-4 h-4 text-gray-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
          </svg>
        </div>
      </div>

      {/* Table */}
      <div className="table-container">
        {isLoading ? (
          <LoadingSpinner message="Loading vehicles..." />
        ) : (
          <>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="bg-gray-50 dark:bg-gray-800/50">
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Plate Number</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Type</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Brand</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Model</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Color</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Detections</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Last Seen</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Status</th>
                    <th className="px-4 py-3 text-right text-xs font-semibold text-gray-500 uppercase">Actions</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                  {data?.content.map((vehicle) => (
                    <motion.tr
                      key={vehicle.id}
                      initial={{ opacity: 0 }}
                      animate={{ opacity: 1 }}
                      className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors"
                    >
                      <td className="px-4 py-3">
                        <Link to={`/vehicles/${vehicle.id}`} className="text-sm font-medium text-primary-600 hover:underline">
                          {vehicle.plateNumber || 'N/A'}
                        </Link>
                      </td>
                      <td className="px-4 py-3 text-sm"><StatusBadge status={vehicle.type} /></td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{vehicle.brand || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{vehicle.model || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{vehicle.color || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{vehicle.totalDetections}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(vehicle.lastSeenAt)}</td>
                      <td className="px-4 py-3">
                        {vehicle.isBlacklisted ? <StatusBadge status="BLACKLISTED" /> : <StatusBadge status="ACTIVE" />}
                      </td>
                      <td className="px-4 py-3 text-right">
                        <Link to={`/vehicles/${vehicle.id}`} className="text-sm text-primary-600 hover:underline">
                          View
                        </Link>
                      </td>
                    </motion.tr>
                  ))}
                </tbody>
              </table>
            </div>

            {/* Pagination */}
            <div className="flex items-center justify-between px-4 py-3 border-t border-gray-200 dark:border-gray-700">
              <div className="flex items-center gap-2">
                <span className="text-sm text-gray-500">Rows per page:</span>
                <select
                  value={size}
                  onChange={(e) => setSize(Number(e.target.value))}
                  className="px-2 py-1 rounded border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm"
                >
                  <option value={10}>10</option>
                  <option value={25}>25</option>
                  <option value={50}>50</option>
                </select>
              </div>
              <div className="flex items-center gap-2 text-sm text-gray-500">
                <span>Page {page + 1} of {data?.totalPages || 1}</span>
                <button
                  onClick={() => setPage(Math.max(0, page - 1))}
                  disabled={page === 0}
                  className="p-1 rounded hover:bg-gray-100 dark:hover:bg-gray-700 disabled:opacity-50"
                >
                  <svg className="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
                  </svg>
                </button>
                <button
                  onClick={() => setPage(page + 1)}
                  disabled={page + 1 >= (data?.totalPages || 1)}
                  className="p-1 rounded hover:bg-gray-100 dark:hover:bg-gray-700 disabled:opacity-50"
                >
                  <svg className="w-5 h-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" />
                  </svg>
                </button>
              </div>
            </div>
          </>
        )}
      </div>
    </div>
  );
}
