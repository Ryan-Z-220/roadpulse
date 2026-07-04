export type AnomalySeverity = 'NORMAL' | 'LOW' | 'MEDIUM' | 'HIGH'

export interface SensorReading {
  id: string
  deviceId: string
  journeyId: string
  recordedAt: string
  latitude: number
  longitude: number
  verticalAccelerationMps2: number
  speedKph: number | null
  severity: AnomalySeverity
  anomalyCandidate: boolean
  createdAt: string
}

export interface ReadingSummary {
  total: number
  anomalyCandidates: number
  low: number
  medium: number
  high: number
}

export interface SensorReadingRequest {
  deviceId: string
  journeyId: string
  recordedAt: string
  latitude: number
  longitude: number
  verticalAccelerationMps2: number
  speedKph: number
}
