import { useState } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { motion } from 'framer-motion';
import { cameraApi } from '@/api/camera.api';
import PageHeader from '@/components/common/PageHeader';
import StatusBadge from '@/components/common/StatusBadge';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import EmptyState from '@/components/common/EmptyState';
import ConfirmDialog from '@/components/common/ConfirmDialog';
import { formatDateTime, formatTimeAgo } from '@/utils/formatters';
import { CAMERA_TYPES } from '@/utils/constants';
import type { Camera, CameraFormData } from '@/types/camera.types';

export default function CameraManagementPage() {
  const [viewMode, setViewMode] = useState<'grid' | 'list'>('grid');
  const [showForm, setShowForm] = useState(false);
  const [editingCamera, setEditingCamera] = useState<Camera | null>(null);
  const [deleteId, setDeleteId] = useState<number | null>(null);
  const [formData, setFormData] = useState<CameraFormData>({
    name: '', location: '', latitude: 0, longitude: 0, type: 'IP', url: '',
    username: '', password: '', speedLimit: 60, direction: 'BOTH', laneCount: 2, isActive: true,
  });
  const queryClient = useQueryClient();

  const { data: cameras, isLoading } = useQuery({
    queryKey: ['cameras'],
    queryFn: cameraApi.getAll,
    refetchInterval: 30000,
  });

  const createMutation = useMutation({
    mutationFn: (data: CameraFormData) => cameraApi.create(data),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['cameras'] }); setShowForm(false); resetForm(); },
  });

  const updateMutation = useMutation({
    mutationFn: ({ id, data }: { id: number; data: Partial<CameraFormData> }) => cameraApi.update(id, data),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['cameras'] }); setShowForm(false); setEditingCamera(null); resetForm(); },
  });

  const deleteMutation = useMutation({
    mutationFn: (id: number) => cameraApi.delete(id),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['cameras'] }); setDeleteId(null); },
  });

  const toggleMutation = useMutation({
    mutationFn: ({ id, active }: { id: number; active: boolean }) => cameraApi.toggleStatus(id, active),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['cameras'] }); },
  });

  const resetForm = () => {
    setFormData({ name: '', location: '', latitude: 0, longitude: 0, type: 'IP', url: '', username: '', password: '', speedLimit: 60, direction: 'BOTH', laneCount: 2, isActive: true });
  };

  const openEditForm = (camera: Camera) => {
    setEditingCamera(camera);
    setFormData({
      name: camera.name, location: camera.location, latitude: camera.latitude, longitude: camera.longitude,
      type: camera.type, url: camera.url, username: '', password: '', speedLimit: camera.speedLimit,
      direction: camera.direction, laneCount: camera.laneCount, isActive: camera.isActive,
    });
    setShowForm(true);
  };

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    if (editingCamera) {
      updateMutation.mutate({ id: editingCamera.id, data: formData });
    } else {
      createMutation.mutate(formData);
    }
  };

  if (isLoading) return <LoadingSpinner message="Loading cameras..." />;

  return (
    <div>
      <PageHeader
        title="Camera Management"
        subtitle={`${cameras?.length || 0} cameras configured`}
        actions={
          <div className="flex gap-2">
            <div className="flex border border-gray-300 dark:border-gray-600 rounded-lg overflow-hidden">
              <button onClick={() => setViewMode('grid')} className={`px-3 py-2 text-sm ${viewMode === 'grid' ? 'bg-primary-600 text-white' : 'bg-white dark:bg-gray-700 text-gray-700 dark:text-gray-300'}`}>
                <svg className="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2V6zM14 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V6zM4 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2v-2zM14 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z" /></svg>
              </button>
              <button onClick={() => setViewMode('list')} className={`px-3 py-2 text-sm ${viewMode === 'list' ? 'bg-primary-600 text-white' : 'bg-white dark:bg-gray-700 text-gray-700 dark:text-gray-300'}`}>
                <svg className="w-4 h-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 6h16M4 12h16M4 18h16" /></svg>
              </button>
            </div>
            <button onClick={() => { resetForm(); setEditingCamera(null); setShowForm(!showForm); }} className="px-4 py-2 bg-primary-600 hover:bg-primary-700 text-white rounded-lg text-sm font-medium">
              {showForm ? 'Cancel' : 'Add Camera'}
            </button>
          </div>
        }
      />

      {showForm && (
        <motion.div initial={{ opacity: 0, y: -10 }} animate={{ opacity: 1, y: 0 }} className="stat-card mb-6">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">{editingCamera ? 'Edit Camera' : 'Add New Camera'}</h3>
          <form onSubmit={handleSubmit} className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Name *</label>
              <input type="text" value={formData.name} onChange={(e) => setFormData({ ...formData, name: e.target.value })} required className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Location *</label>
              <input type="text" value={formData.location} onChange={(e) => setFormData({ ...formData, location: e.target.value })} required className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Type</label>
              <select value={formData.type} onChange={(e) => setFormData({ ...formData, type: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
                {CAMERA_TYPES.map((t) => <option key={t} value={t}>{t}</option>)}
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">URL</label>
              <input type="text" value={formData.url} onChange={(e) => setFormData({ ...formData, url: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Speed Limit (km/h)</label>
              <input type="number" value={formData.speedLimit} onChange={(e) => setFormData({ ...formData, speedLimit: Number(e.target.value) })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Direction</label>
              <select value={formData.direction} onChange={(e) => setFormData({ ...formData, direction: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
                <option value="BOTH">Both</option>
                <option value="INCOMING">Incoming</option>
                <option value="OUTGOING">Outgoing</option>
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Lane Count</label>
              <input type="number" min={1} max={10} value={formData.laneCount} onChange={(e) => setFormData({ ...formData, laneCount: Number(e.target.value) })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div className="flex items-center gap-3 pt-6">
              <input type="checkbox" id="isActive" checked={formData.isActive} onChange={(e) => setFormData({ ...formData, isActive: e.target.checked })} className="rounded border-gray-300 dark:border-gray-600" />
              <label htmlFor="isActive" className="text-sm font-medium text-gray-700 dark:text-gray-300">Active</label>
            </div>
            <div className="md:col-span-2 lg:col-span-3 flex justify-end gap-3 pt-4">
              <button type="button" onClick={() => { setShowForm(false); resetForm(); setEditingCamera(null); }} className="px-4 py-2 text-sm font-medium text-gray-700 bg-gray-100 hover:bg-gray-200 dark:text-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 rounded-lg">Cancel</button>
              <button type="submit" disabled={createMutation.isPending || updateMutation.isPending} className="px-4 py-2 text-sm font-medium text-white bg-primary-600 hover:bg-primary-700 rounded-lg disabled:opacity-50">
                {editingCamera ? 'Update' : 'Add'} Camera
              </button>
            </div>
          </form>
        </motion.div>
      )}

      {!cameras || cameras.length === 0 ? (
        <EmptyState
          title="No cameras configured"
          description="Add a camera to start monitoring traffic."
          icon={<svg className="w-12 h-12" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" /></svg>}
          action={<button onClick={() => { resetForm(); setEditingCamera(null); setShowForm(true); }} className="px-4 py-2 bg-primary-600 hover:bg-primary-700 text-white rounded-lg text-sm font-medium">Add Camera</button>}
        />
      ) : viewMode === 'grid' ? (
        <div className="card-grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4">
          {cameras.map((camera) => (
            <motion.div key={camera.id} initial={{ opacity: 0, scale: 0.95 }} animate={{ opacity: 1, scale: 1 }} className="stat-card">
              <div className="flex items-start justify-between mb-3">
                <div className="flex items-center gap-2">
                  <div className={`w-2 h-2 rounded-full ${camera.status === 'ONLINE' ? 'bg-green-500' : camera.status === 'ERROR' ? 'bg-red-500' : 'bg-yellow-500'}`} />
                  <h3 className="font-semibold text-gray-900 dark:text-white">{camera.name}</h3>
                </div>
                <StatusBadge status={camera.status} />
              </div>
              <p className="text-sm text-gray-500 mb-1">{camera.location}</p>
              <p className="text-xs text-gray-400 mb-3">{camera.type} · {camera.direction} · {camera.laneCount} lanes</p>
              <div className="flex items-center justify-between text-xs text-gray-400 mb-3">
                <span>Speed limit: {camera.speedLimit} km/h</span>
                <span>Last: {formatTimeAgo(camera.lastHeartbeatAt)}</span>
              </div>
              <div className="flex gap-2 pt-2 border-t border-gray-100 dark:border-gray-700">
                <button onClick={() => openEditForm(camera)} className="flex-1 px-3 py-1.5 text-xs font-medium text-primary-600 bg-primary-50 hover:bg-primary-100 dark:text-primary-400 dark:bg-primary-900/20 dark:hover:bg-primary-900/30 rounded-lg transition-colors">Edit</button>
                <button onClick={() => toggleMutation.mutate({ id: camera.id, active: !camera.isActive })} className="flex-1 px-3 py-1.5 text-xs font-medium text-gray-600 bg-gray-100 hover:bg-gray-200 dark:text-gray-300 dark:bg-gray-700 dark:hover:bg-gray-600 rounded-lg transition-colors">
                  {camera.isActive ? 'Deactivate' : 'Activate'}
                </button>
                <button onClick={() => setDeleteId(camera.id)} className="px-3 py-1.5 text-xs font-medium text-red-600 bg-red-50 hover:bg-red-100 dark:text-red-400 dark:bg-red-900/20 dark:hover:bg-red-900/30 rounded-lg transition-colors">Delete</button>
              </div>
            </motion.div>
          ))}
        </div>
      ) : (
        <div className="table-container">
          <div className="overflow-x-auto">
            <table className="w-full">
              <thead>
                <tr className="bg-gray-50 dark:bg-gray-800/50">
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Status</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Name</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Location</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Type</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Speed Limit</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Direction</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Lanes</th>
                  <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Last Heartbeat</th>
                  <th className="px-4 py-3 text-right text-xs font-semibold text-gray-500 uppercase">Actions</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                {cameras.map((camera) => (
                  <motion.tr key={camera.id} initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
                    <td className="px-4 py-3"><StatusBadge status={camera.status} /></td>
                    <td className="px-4 py-3 text-sm font-medium text-gray-900 dark:text-white">{camera.name}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{camera.location}</td>
                    <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{camera.type}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{camera.speedLimit} km/h</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{camera.direction}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{camera.laneCount}</td>
                    <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(camera.lastHeartbeatAt)}</td>
                    <td className="px-4 py-3 text-right">
                      <div className="flex justify-end gap-2">
                        <button onClick={() => openEditForm(camera)} className="text-sm text-primary-600 hover:underline">Edit</button>
                        <button onClick={() => toggleMutation.mutate({ id: camera.id, active: !camera.isActive })} className="text-sm text-gray-600 hover:underline">{camera.isActive ? 'Deactivate' : 'Activate'}</button>
                        <button onClick={() => setDeleteId(camera.id)} className="text-sm text-red-600 hover:underline">Delete</button>
                      </div>
                    </td>
                  </motion.tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}

      <ConfirmDialog open={deleteId !== null} title="Delete Camera" message="Are you sure you want to delete this camera? This action cannot be undone." confirmText="Delete" onConfirm={() => deleteId && deleteMutation.mutate(deleteId)} onCancel={() => setDeleteId(null)} severity="error" />
    </div>
  );
}
