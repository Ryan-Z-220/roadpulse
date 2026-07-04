import type { AnomalySeverity } from './types'

export function severityLabel(severity: AnomalySeverity): string {
  switch (severity) {
    case 'NORMAL':
      return 'Normal'
    case 'LOW':
      return 'Low'
    case 'MEDIUM':
      return 'Medium'
    case 'HIGH':
      return 'High'
  }
}

export function formatCoordinate(value: number): string {
  return value.toFixed(5)
}
