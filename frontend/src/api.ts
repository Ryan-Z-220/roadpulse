import type { ReadingSummary, SensorReading, SensorReadingRequest } from './types'

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080/api'

async function parseResponse<T>(response: Response): Promise<T> {
  if (!response.ok) {
    const message = await response.text()
    throw new Error(message || `Request failed with status ${response.status}`)
  }
  return response.json() as Promise<T>
}

export async function getReadings(anomaliesOnly: boolean): Promise<SensorReading[]> {
  const response = await fetch(
    `${API_BASE_URL}/v1/readings?anomaliesOnly=${String(anomaliesOnly)}`,
  )
  return parseResponse<SensorReading[]>(response)
}

export async function getSummary(): Promise<ReadingSummary> {
  const response = await fetch(`${API_BASE_URL}/v1/readings/summary`)
  return parseResponse<ReadingSummary>(response)
}

export async function createReading(
  request: SensorReadingRequest,
): Promise<SensorReading> {
  const response = await fetch(`${API_BASE_URL}/v1/readings`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(request),
  })
  return parseResponse<SensorReading>(response)
}
