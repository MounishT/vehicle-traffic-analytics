import { useState } from 'react';
import PageHeader from '@/components/common/PageHeader';
import StatusBadge from '@/components/common/StatusBadge';
import { useCamera } from '@/hooks/useCamera';

export default function LiveMonitoringPage() {
  const { videoRef, isStreaming, startCamera, stopCamera, captureSnapshot } = useCamera();
  const [selectedCamera, setSelectedCamera] = useState('usb');
  const [isFullscreen, setIsFullscreen] = useState(false);

  const toggleFullscreen = () => {
    if (!document.fullscreenElement) {
      document.documentElement.requestFullscreen();
      setIsFullscreen(true);
    } else {
      document.exitFullscreen();
      setIsFullscreen(false);
    }
  };

  const handleSnapshot = () => {
    const snap = captureSnapshot();
    if (snap) {
      const link = document.createElement('a');
      link.download = `snapshot-${Date.now()}.jpg`;
      link.href = snap;
      link.click();
    }
  };

  return (
    <div>
      <PageHeader
        title="Live Monitoring"
        subtitle="Real-time camera feeds with AI-powered vehicle detection"
        actions={
          <div className="flex gap-2">
            <button
              onClick={isStreaming ? stopCamera : startCamera}
              className={`px-4 py-2 rounded-lg text-sm font-medium transition-colors ${
                isStreaming
                  ? 'bg-red-500 hover:bg-red-600 text-white'
                  : 'bg-primary-600 hover:bg-primary-700 text-white'
              }`}
            >
              {isStreaming ? 'Stop Camera' : 'Start Camera'}
            </button>
            {isStreaming && (
              <>
                <button onClick={handleSnapshot} className="px-4 py-2 bg-gray-600 hover:bg-gray-700 text-white rounded-lg text-sm font-medium">
                  Snapshot
                </button>
                <button onClick={toggleFullscreen} className="px-4 py-2 bg-gray-600 hover:bg-gray-700 text-white rounded-lg text-sm font-medium">
                  {isFullscreen ? 'Exit Fullscreen' : 'Fullscreen'}
                </button>
              </>
            )}
          </div>
        }
      />

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Video Feed */}
        <div className="lg:col-span-2">
          <div className="stat-card p-0 overflow-hidden">
            <div className="relative bg-black aspect-video flex items-center justify-center">
              {isStreaming ? (
                <video
                  ref={videoRef}
                  autoPlay
                  playsInline
                  muted
                  className="w-full h-full object-contain"
                />
              ) : (
                <div className="text-center text-gray-400">
                  <svg className="w-16 h-16 mx-auto mb-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={1.5} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                  </svg>
                  <p className="text-sm">Click "Start Camera" to begin</p>
                </div>
              )}

              {/* Detection Overlay */}
              {isStreaming && (
                <div className="absolute top-4 left-4 flex gap-2">
                  <StatusBadge status={isStreaming ? 'ONLINE' : 'OFFLINE'} size="md" />
                  <span className="px-2 py-1 bg-black/50 text-white text-xs rounded-full">
                    AI: Active
                  </span>
                </div>
              )}
            </div>
          </div>
        </div>

        {/* Detection Panel */}
        <div className="space-y-4">
          <div className="stat-card">
            <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Detection Info</h3>
            {isStreaming ? (
              <div className="space-y-3">
                <div className="flex justify-between text-sm">
                  <span className="text-gray-500">Vehicles Detected</span>
                  <span className="font-medium">0</span>
                </div>
                <div className="flex justify-between text-sm">
                  <span className="text-gray-500">Frame Rate</span>
                  <span className="font-medium">30 FPS</span>
                </div>
                <div className="flex justify-between text-sm">
                  <span className="text-gray-500">Resolution</span>
                  <span className="font-medium">1920x1080</span>
                </div>
                <div className="flex justify-between text-sm">
                  <span className="text-gray-500">AI Processing</span>
                  <span className="font-medium text-green-600">Active</span>
                </div>
              </div>
            ) : (
              <p className="text-sm text-gray-500">Start the camera to see detection data</p>
            )}
          </div>

          <div className="stat-card">
            <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Camera Source</h3>
            <select
              value={selectedCamera}
              onChange={(e) => setSelectedCamera(e.target.value)}
              className="w-full px-3 py-2 rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-sm"
            >
              <option value="usb">USB Camera</option>
              <option value="ip">IP Camera</option>
              <option value="rtsp">RTSP Stream</option>
              <option value="file">Recorded Video</option>
            </select>
          </div>
        </div>
      </div>
    </div>
  );
}
