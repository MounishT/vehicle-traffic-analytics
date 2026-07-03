import { useState } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { motion } from 'framer-motion';
import { tripApi } from '@/api/trip.api';
import PageHeader from '@/components/common/PageHeader';
import StatusBadge from '@/components/common/StatusBadge';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import EmptyState from '@/components/common/EmptyState';
import ConfirmDialog from '@/components/common/ConfirmDialog';
import { usePagination } from '@/hooks/usePagination';
import { formatDateTime, formatDuration, formatSpeed } from '@/utils/formatters';
import { TRIP_STATUSES } from '@/utils/constants';
import type { Trip } from '@/types/common.types';

export default function TripsPage() {
  const { page, size, setPage, setSize, search, setSearch } = usePagination();
  const [showForm, setShowForm] = useState(false);
  const [editingTrip, setEditingTrip] = useState<Trip | null>(null);
  const [deleteId, setDeleteId] = useState<number | null>(null);
  const [formData, setFormData] = useState({
    vehicleId: '',
    driverName: '',
    route: '',
    startLocation: '',
    endLocation: '',
    notes: '',
  });
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery({
    queryKey: ['trips', page, size, search],
    queryFn: () => tripApi.getAll({ page, size, search, sortBy: 'createdAt', sortDir: 'desc' }),
  });

  const createMutation = useMutation({
    mutationFn: (data: any) => tripApi.create(data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['trips'] });
      setShowForm(false);
      resetForm();
    },
  });

  const updateMutation = useMutation({
    mutationFn: ({ id, data }: { id: number; data: any }) => tripApi.update(id, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['trips'] });
      setShowForm(false);
      setEditingTrip(null);
      resetForm();
    },
  });

  const deleteMutation = useMutation({
    mutationFn: (id: number) => tripApi.delete(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['trips'] });
      setDeleteId(null);
    },
  });

  const resetForm = () => {
    setFormData({ vehicleId: '', driverName: '', route: '', startLocation: '', endLocation: '', notes: '' });
  };

  const openEditForm = (trip: Trip) => {
    setEditingTrip(trip);
    setFormData({
      vehicleId: trip.vehicleId?.toString() || '',
      driverName: trip.driverName || '',
      route: trip.route || '',
      startLocation: trip.startLocation || '',
      endLocation: trip.endLocation || '',
      notes: trip.notes || '',
    });
    setShowForm(true);
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (editingTrip) {
      updateMutation.mutate({ id: editingTrip.id, data: formData });
    } else {
      createMutation.mutate(formData);
    }
  };

  return (
    <div>
      <PageHeader
        title="Trips"
        subtitle={`${data?.totalElements || 0} trips in the system`}
        actions={
          <button
            onClick={() => { resetForm(); setEditingTrip(null); setShowForm(!showForm); }}
            className={`px-4 py-2 rounded-lg text-sm font-medium transition-colors ${
              showForm ? 'bg-gray-500 hover:bg-gray-600 text-white' : 'bg-primary-600 hover:bg-primary-700 text-white'
            }`}
          >
            {showForm ? 'Cancel' : 'New Trip'}
          </button>
        }
      />

      {showForm && (
        <motion.div initial={{ opacity: 0, y: -10 }} animate={{ opacity: 1, y: 0 }} className="stat-card mb-6">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">
            {editingTrip ? 'Edit Trip' : 'Create New Trip'}
          </h3>
          <form onSubmit={handleSubmit} className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Vehicle ID</label>
              <input type="number" value={formData.vehicleId} onChange={(e) => setFormData({ ...formData, vehicleId: e.target.value })} required className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Driver Name</label>
              <input type="text" value={formData.driverName} onChange={(e) => setFormData({ ...formData, driverName: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Route</label>
              <input type="text" value={formData.route} onChange={(e) => setFormData({ ...formData, route: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Start Location</label>
              <input type="text" value={formData.startLocation} onChange={(e) => setFormData({ ...formData, startLocation: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">End Location</label>
              <input type="text" value={formData.endLocation} onChange={(e) => setFormData({ ...formData, endLocation: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div className="md:col-span-2 lg:col-span-3">
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Notes</label>
              <textarea value={formData.notes} onChange={(e) => setFormData({ ...formData, notes: e.target.value })} rows={2} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div className="md:col-span-2 lg:col-span-3 flex justify-end gap-3">
              <button type="button" onClick={() => { setShowForm(false); resetForm(); setEditingTrip(null); }} className="px-4 py-2 text-sm font-medium text-gray-700 bg-gray-100 hover:bg-gray-200 dark:text-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 rounded-lg">Cancel</button>
              <button type="submit" disabled={createMutation.isPending || updateMutation.isPending} className="px-4 py-2 text-sm font-medium text-white bg-primary-600 hover:bg-primary-700 rounded-lg disabled:opacity-50">
                {editingTrip ? 'Update' : 'Create'} Trip
              </button>
            </div>
          </form>
        </motion.div>
      )}

      <div className="table-container">
        {isLoading ? (
          <LoadingSpinner message="Loading trips..." />
        ) : !data || data.content.length === 0 ? (
          <EmptyState
            title="No trips found"
            description="No trips have been recorded yet."
            icon={<svg className="w-12 h-12" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M9 20l-5.447-2.724A1 1 0 013 16.382V5.618a1 1 0 011.447-.894L9 7m0 13l6-3m-6 3V7m6 10l4.553 2.276A1 1 0 0021 18.382V7.618a1 1 0 00-.553-.894L15 4m0 13V4m0 0L9 7" /></svg>}
          />
        ) : (
          <>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="bg-gray-50 dark:bg-gray-800/50">
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">ID</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Vehicle</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Driver</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Route</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Duration</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Distance</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Status</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Started</th>
                    <th className="px-4 py-3 text-right text-xs font-semibold text-gray-500 uppercase">Actions</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                  {data.content.map((trip: Trip) => (
                    <motion.tr key={trip.id} initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
                      <td className="px-4 py-3 text-sm font-medium text-gray-900 dark:text-white">#{trip.id}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{trip.vehiclePlate || trip.vehicleId || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{trip.driverName || '-'}</td>
                      <td className="px-4 py-3 text-sm text-gray-500 max-w-[200px] truncate">{trip.route || `${trip.startLocation || '?'} → ${trip.endLocation || '?'}`}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">{formatDuration(trip.durationSeconds)}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">{trip.distanceMeters ? `${(trip.distanceMeters / 1000).toFixed(1)} km` : '-'}</td>
                      <td className="px-4 py-3"><StatusBadge status={trip.status} /></td>
                      <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(trip.startedAt)}</td>
                      <td className="px-4 py-3 text-right">
                        <div className="flex justify-end gap-2">
                          <button onClick={() => openEditForm(trip)} className="text-sm text-primary-600 hover:underline">Edit</button>
                          <button onClick={() => setDeleteId(trip.id)} className="text-sm text-red-600 hover:underline">Delete</button>
                        </div>
                      </td>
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

      <ConfirmDialog
        open={deleteId !== null}
        title="Delete Trip"
        message="Are you sure you want to delete this trip? This action cannot be undone."
        confirmText="Delete"
        onConfirm={() => deleteId && deleteMutation.mutate(deleteId)}
        onCancel={() => setDeleteId(null)}
        severity="error"
      />
    </div>
  );
}
