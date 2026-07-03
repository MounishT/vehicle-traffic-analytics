import { useState } from 'react';
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { motion } from 'framer-motion';
import { reportApi } from '@/api/trip.api';
import PageHeader from '@/components/common/PageHeader';
import StatusBadge from '@/components/common/StatusBadge';
import LoadingSpinner from '@/components/common/LoadingSpinner';
import EmptyState from '@/components/common/EmptyState';
import ConfirmDialog from '@/components/common/ConfirmDialog';
import { usePagination } from '@/hooks/usePagination';
import { formatDateTime } from '@/utils/formatters';
import { REPORT_TYPES, REPORT_FORMATS } from '@/utils/constants';
import type { Report } from '@/types/common.types';

export default function ReportsPage() {
  const { page, size, setPage, setSize } = usePagination();
  const [showGenerator, setShowGenerator] = useState(false);
  const [deleteId, setDeleteId] = useState<number | null>(null);
  const [generateForm, setGenerateForm] = useState({ type: 'DAILY', format: 'PDF', startDate: '', endDate: '', title: '' });
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery({
    queryKey: ['reports', page, size],
    queryFn: () => reportApi.getAll({ page, size, sortBy: 'createdAt', sortDir: 'desc' }),
  });

  const generateMutation = useMutation({
    mutationFn: (data: any) => reportApi.generate(data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['reports'] });
      setShowGenerator(false);
    },
  });

  const deleteMutation = useMutation({
    mutationFn: (id: number) => reportApi.delete(id),
    onSuccess: () => { queryClient.invalidateQueries({ queryKey: ['reports'] }); setDeleteId(null); },
  });

  const handleDownload = async (id: number) => {
    try {
      const blob = await reportApi.download(id);
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = `report-${id}.pdf`;
      link.click();
      window.URL.revokeObjectURL(url);
    } catch {
      console.error('Failed to download report');
    }
  };

  const handleGenerate = (e: React.FormEvent) => {
    e.preventDefault();
    generateMutation.mutate(generateForm);
  };

  return (
    <div>
      <PageHeader
        title="Reports"
        subtitle={`${data?.totalElements || 0} reports generated`}
        actions={
          <button onClick={() => setShowGenerator(!showGenerator)} className={`px-4 py-2 rounded-lg text-sm font-medium transition-colors ${showGenerator ? 'bg-gray-500 hover:bg-gray-600 text-white' : 'bg-primary-600 hover:bg-primary-700 text-white'}`}>
            {showGenerator ? 'Cancel' : 'Generate Report'}
          </button>
        }
      />

      {showGenerator && (
        <motion.div initial={{ opacity: 0, y: -10 }} animate={{ opacity: 1, y: 0 }} className="stat-card mb-6">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Generate New Report</h3>
          <form onSubmit={handleGenerate} className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Title</label>
              <input type="text" value={generateForm.title} onChange={(e) => setGenerateForm({ ...generateForm, title: e.target.value })} placeholder="Monthly Traffic Report" className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Report Type</label>
              <select value={generateForm.type} onChange={(e) => setGenerateForm({ ...generateForm, type: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
                {REPORT_TYPES.map((t) => <option key={t} value={t}>{t}</option>)}
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Format</label>
              <select value={generateForm.format} onChange={(e) => setGenerateForm({ ...generateForm, format: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm">
                {REPORT_FORMATS.map((f) => <option key={f} value={f}>{f}</option>)}
              </select>
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">Start Date</label>
              <input type="date" value={generateForm.startDate} onChange={(e) => setGenerateForm({ ...generateForm, startDate: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div>
              <label className="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">End Date</label>
              <input type="date" value={generateForm.endDate} onChange={(e) => setGenerateForm({ ...generateForm, endDate: e.target.value })} className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm" />
            </div>
            <div className="flex items-end gap-3 md:col-span-2 lg:col-span-3">
              <button type="submit" disabled={generateMutation.isPending} className="px-6 py-2 text-sm font-medium text-white bg-primary-600 hover:bg-primary-700 rounded-lg disabled:opacity-50">
                {generateMutation.isPending ? 'Generating...' : 'Generate'}
              </button>
            </div>
          </form>
        </motion.div>
      )}

      <div className="table-container">
        {isLoading ? (
          <LoadingSpinner message="Loading reports..." />
        ) : !data || data.content.length === 0 ? (
          <EmptyState
            title="No reports generated"
            description="Generate your first report to see it listed here."
            icon={<svg className="w-12 h-12" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" /></svg>}
            action={<button onClick={() => setShowGenerator(true)} className="px-4 py-2 bg-primary-600 hover:bg-primary-700 text-white rounded-lg text-sm font-medium">Generate Report</button>}
          />
        ) : (
          <>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="bg-gray-50 dark:bg-gray-800/50">
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Title</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Type</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Format</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Period</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Status</th>
                    <th className="px-4 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Generated</th>
                    <th className="px-4 py-3 text-right text-xs font-semibold text-gray-500 uppercase">Actions</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-200 dark:divide-gray-700">
                  {data.content.map((report: Report) => (
                    <motion.tr key={report.id} initial={{ opacity: 0 }} animate={{ opacity: 1 }} className="hover:bg-gray-50 dark:hover:bg-gray-800/50 transition-colors">
                      <td className="px-4 py-3 text-sm font-medium text-gray-900 dark:text-white">{report.title || `Report #${report.id}`}</td>
                      <td className="px-4 py-3"><StatusBadge status={report.type} /></td>
                      <td className="px-4 py-3 text-sm text-gray-700 dark:text-gray-300">{report.format}</td>
                      <td className="px-4 py-3 text-sm text-gray-500">
                        {report.startDate ? `${report.startDate} - ${report.endDate || 'present'}` : '-'}
                      </td>
                      <td className="px-4 py-3"><StatusBadge status={report.status || 'COMPLETED'} /></td>
                      <td className="px-4 py-3 text-sm text-gray-500">{formatDateTime(report.createdAt)}</td>
                      <td className="px-4 py-3 text-right">
                        <div className="flex justify-end gap-2">
                          <button onClick={() => handleDownload(report.id)} className="text-sm text-primary-600 hover:underline">Download</button>
                          <button onClick={() => setDeleteId(report.id)} className="text-sm text-red-600 hover:underline">Delete</button>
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

      <ConfirmDialog open={deleteId !== null} title="Delete Report" message="Are you sure you want to delete this report?" confirmText="Delete" onConfirm={() => deleteId && deleteMutation.mutate(deleteId)} onCancel={() => setDeleteId(null)} severity="error" />
    </div>
  );
}
