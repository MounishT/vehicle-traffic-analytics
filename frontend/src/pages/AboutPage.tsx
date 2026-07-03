import { motion } from 'framer-motion';
import PageHeader from '@/components/common/PageHeader';
import { useAuth } from '@/hooks/useAuth';

const systemInfo = {
  appName: 'Vehicle Traffic Analytics',
  version: '2.1.0',
  buildNumber: '2024.06.15-01',
  nodeVersion: '18.18.0',
  database: 'PostgreSQL 15.4',
  redisVersion: '7.2.0',
  pythonVersion: '3.11.5',
  pytorchVersion: '2.0.1',
  opencvVersion: '4.8.0',
  ffmpegVersion: '6.0',
  apiGateway: 'Nginx 1.24.0',
  containerRuntime: 'Docker 24.0.6',
  yoloModel: 'YOLOv8s (custom trained)',
  licensePlateModel: 'PaddleOCR',
  supportedCameras: 'USB, IP, RTSP, File',
  maxConcurrentStreams: 16,
};

const teamMembers = [
  { name: 'Dr. Rajesh Kumar', role: 'Project Lead & AI Architect', avatar: 'RK' },
  { name: 'Priya Sharma', role: 'Full Stack Developer', avatar: 'PS' },
  { name: 'Amit Patel', role: 'Computer Vision Engineer', avatar: 'AP' },
  { name: 'Sneha Reddy', role: 'DevOps & Infrastructure', avatar: 'SR' },
  { name: 'Vikram Singh', role: 'UI/UX Designer', avatar: 'VS' },
  { name: 'Ananya Gupta', role: 'Data Analyst', avatar: 'AG' },
];

export default function AboutPage() {
  const { user } = useAuth();

  return (
    <div>
      <PageHeader title="About" subtitle="System information and version details" />

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6 mb-6">
        {/* App Info */}
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="lg:col-span-2 stat-card">
          <div className="flex items-center gap-4 mb-6">
            <div className="w-16 h-16 rounded-xl bg-primary-100 dark:bg-primary-900/30 flex items-center justify-center">
              <svg className="w-8 h-8 text-primary-600 dark:text-primary-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 17a1 1 0 018 0H9zm-4-4a5 5 0 0110 0H5z" />
              </svg>
            </div>
            <div>
              <h2 className="text-2xl font-bold text-gray-900 dark:text-white">{systemInfo.appName}</h2>
              <p className="text-sm text-gray-500">Version {systemInfo.version} (Build {systemInfo.buildNumber})</p>
            </div>
          </div>
          <p className="text-gray-600 dark:text-gray-400 mb-6">
            An intelligent traffic monitoring and vehicle analytics platform powered by AI-driven computer vision.
            Designed for real-time vehicle detection, license plate recognition, speed monitoring, passenger counting,
            and comprehensive traffic analytics for modern smart city infrastructure.
          </p>
          <div className="grid grid-cols-2 md:grid-cols-3 gap-4">
            {Object.entries(systemInfo).slice(0, 12).map(([key, value]) => (
              <div key={key} className="p-3 bg-gray-50 dark:bg-gray-700/50 rounded-lg">
                <p className="text-xs text-gray-500 dark:text-gray-400 mb-1">{key.replace(/([A-Z])/g, ' $1').replace(/^./, (s) => s.toUpperCase())}</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">{value}</p>
              </div>
            ))}
          </div>
        </motion.div>

        {/* Quick Stats */}
        <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
          <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Quick Stats</h3>
          <div className="space-y-4">
            {[
              { label: 'Logged in as', value: `@${user?.username}` },
              { label: 'Your role', value: user?.roles?.join(', ') || '-' },
              { label: 'AI Model', value: systemInfo.yoloModel },
              { label: 'Max Streams', value: systemInfo.maxConcurrentStreams.toString() },
              { label: 'LPR Engine', value: systemInfo.licensePlateModel },
              { label: 'Supported Cameras', value: systemInfo.supportedCameras },
            ].map((item) => (
              <div key={item.label} className="pb-3 border-b border-gray-100 dark:border-gray-700 last:border-0 last:pb-0">
                <p className="text-xs text-gray-500 mb-1">{item.label}</p>
                <p className="text-sm font-medium text-gray-900 dark:text-white">{item.value}</p>
              </div>
            ))}
          </div>
        </motion.div>
      </div>

      {/* Team */}
      <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card mb-6">
        <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Development Team</h3>
        <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4">
          {teamMembers.map((member) => (
            <div key={member.name} className="flex items-center gap-3 p-3 bg-gray-50 dark:bg-gray-700/50 rounded-lg">
              <div className="w-10 h-10 rounded-full bg-primary-100 dark:bg-primary-900/30 flex items-center justify-center text-sm font-medium text-primary-700 dark:text-primary-300">
                {member.avatar}
              </div>
              <div>
                <p className="text-sm font-medium text-gray-900 dark:text-white">{member.name}</p>
                <p className="text-xs text-gray-500">{member.role}</p>
              </div>
            </div>
          ))}
        </div>
      </motion.div>

      {/* Licenses */}
      <motion.div initial={{ opacity: 0, y: 20 }} animate={{ opacity: 1, y: 0 }} className="stat-card">
        <h3 className="text-lg font-semibold text-gray-900 dark:text-white mb-4">Third-Party Licenses</h3>
        <div className="grid grid-cols-2 md:grid-cols-4 gap-3">
          {['React', 'Node.js', 'PyTorch', 'OpenCV', 'YOLOv8', 'PaddleOCR', 'FFmpeg', 'PostgreSQL', 'Redis', 'Nginx', 'Docker'].map((lib) => (
            <div key={lib} className="p-2 text-center text-sm text-gray-700 dark:text-gray-300 bg-gray-50 dark:bg-gray-700/50 rounded">
              {lib}
            </div>
          ))}
        </div>
        <p className="text-xs text-gray-400 mt-4">
          &copy; {new Date().getFullYear()} Vehicle Traffic Analytics. All rights reserved. Licensed under MIT.
        </p>
      </motion.div>
    </div>
  );
}
