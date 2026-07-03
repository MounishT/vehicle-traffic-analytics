interface StatusBadgeProps {
  status: string;
  size?: 'sm' | 'md';
}

export default function StatusBadge({ status, size = 'sm' }: StatusBadgeProps) {
  const statusClasses: Record<string, string> = {
    ONLINE: 'badge-green',
    OFFLINE: 'badge-red',
    ACTIVE: 'badge-green',
    INACTIVE: 'badge-gray',
    COMPLETED: 'badge-green',
    IN_PROGRESS: 'badge-blue',
    SCHEDULED: 'badge-yellow',
    CANCELLED: 'badge-red',
    DELAYED: 'badge-yellow',
    HEALTHY: 'badge-green',
    DEGRADED: 'badge-yellow',
    DOWN: 'badge-red',
    ERROR: 'badge-red',
    MAINTENANCE: 'badge-yellow',
    DISABLED: 'badge-gray',
    DETECTED: 'badge-blue',
    VERIFIED: 'badge-green',
    DISPUTED: 'badge-yellow',
    IGNORED: 'badge-gray',
    LOW: 'badge-blue',
    MEDIUM: 'badge-yellow',
    HIGH: 'badge-red',
    CRITICAL: 'badge-red',
  };

  return (
    <span className={`${statusClasses[status] || 'badge-gray'} ${size === 'sm' ? 'text-xs' : 'text-sm'}`}>
      {status}
    </span>
  );
}
