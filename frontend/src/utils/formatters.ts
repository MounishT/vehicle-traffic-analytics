import { format, formatDistanceToNow, parseISO } from 'date-fns';

export function formatDate(dateStr: string | null | undefined, fmt = 'MMM dd, yyyy'): string {
  if (!dateStr) return '-';
  try {
    return format(parseISO(dateStr), fmt);
  } catch {
    return dateStr;
  }
}

export function formatDateTime(dateStr: string | null | undefined): string {
  return formatDate(dateStr, 'MMM dd, yyyy HH:mm');
}

export function formatTimeAgo(dateStr: string | null | undefined): string {
  if (!dateStr) return '-';
  try {
    return formatDistanceToNow(parseISO(dateStr), { addSuffix: true });
  } catch {
    return dateStr;
  }
}

export function formatSpeed(speed: number | null | undefined): string {
  if (speed == null) return '-';
  return `${speed.toFixed(1)} km/h`;
}

export function formatPercentage(value: number | null | undefined): string {
  if (value == null) return '-';
  return `${(value * 100).toFixed(1)}%`;
}

export function formatNumber(num: number | null | undefined): string {
  if (num == null) return '0';
  if (num >= 1000000) return `${(num / 1000000).toFixed(1)}M`;
  if (num >= 1000) return `${(num / 1000).toFixed(1)}K`;
  return num.toLocaleString();
}

export function formatBytes(bytes: number | null | undefined): string {
  if (bytes == null) return '0 B';
  if (bytes >= 1073741824) return `${(bytes / 1073741824).toFixed(2)} GB`;
  if (bytes >= 1048576) return `${(bytes / 1048576).toFixed(2)} MB`;
  if (bytes >= 1024) return `${(bytes / 1024).toFixed(2)} KB`;
  return `${bytes} B`;
}

export function formatDuration(seconds: number | null | undefined): string {
  if (seconds == null) return '-';
  const hrs = Math.floor(seconds / 3600);
  const mins = Math.floor((seconds % 3600) / 60);
  const secs = Math.floor(seconds % 60);
  if (hrs > 0) return `${hrs}h ${mins}m ${secs}s`;
  if (mins > 0) return `${mins}m ${secs}s`;
  return `${secs}s`;
}

export function getStatusColor(status: string): string {
  const colors: Record<string, string> = {
    ONLINE: 'green',
    OFFLINE: 'red',
    ACTIVE: 'green',
    INACTIVE: 'gray',
    COMPLETED: 'green',
    IN_PROGRESS: 'blue',
    SCHEDULED: 'yellow',
    CANCELLED: 'red',
    DELAYED: 'orange',
    HEALTHY: 'green',
    DEGRADED: 'yellow',
    DOWN: 'red',
    CRITICAL: 'red',
    HIGH: 'orange',
    MEDIUM: 'yellow',
    LOW: 'blue',
    true: 'green',
    false: 'gray',
  };
  return colors[status] || 'gray';
}
