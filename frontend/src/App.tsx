import { useCallback, useEffect, useState } from 'react'
import { createReading, getReadings, getSummary } from './api'
import { formatCoordinate, severityLabel } from './presentation'
import type { ReadingSummary, SensorReading, SensorReadingRequest } from './types'

const EMPTY_SUMMARY: ReadingSummary = {
  total: 0,
  anomalyCandidates: 0,
  low: 0,
  medium: 0,
  high: 0,
}

const DEMO_ACCELERATIONS = [1.4, 3.8, 6.2, 9.1]

function createDemoRequest(): SensorReadingRequest {
  const index = Math.floor(Math.random() * DEMO_ACCELERATIONS.length)
  const latitudeOffset = Math.random() * 0.01
  const longitudeOffset = Math.random() * 0.01

  return {
    deviceId: 'dashboard-simulator',
    journeyId: 'auckland-demo-journey',
    recordedAt: new Date().toISOString(),
    latitude: -36.8485 + latitudeOffset,
    longitude: 174.7633 + longitudeOffset,
    verticalAccelerationMps2: DEMO_ACCELERATIONS[index],
    speedKph: Math.round(25 + Math.random() * 40),
  }
}

export default function App() {
  const [readings, setReadings] = useState<SensorReading[]>([])
  const [summary, setSummary] = useState<ReadingSummary>(EMPTY_SUMMARY)
  const [anomaliesOnly, setAnomaliesOnly] = useState(true)
  const [loading, setLoading] = useState(true)
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const refresh = useCallback(async () => {
    setLoading(true)
    setError(null)
    try {
      const [nextReadings, nextSummary] = await Promise.all([
        getReadings(anomaliesOnly),
        getSummary(),
      ])
      setReadings(nextReadings)
      setSummary(nextSummary)
    } catch (requestError) {
      setError(
        requestError instanceof Error
          ? requestError.message
          : 'Unable to load RoadPulse data.',
      )
    } finally {
      setLoading(false)
    }
  }, [anomaliesOnly])

  useEffect(() => {
    void refresh()
  }, [refresh])

  async function sendDemoReading() {
    setSubmitting(true)
    setError(null)
    try {
      await createReading(createDemoRequest())
      await refresh()
    } catch (requestError) {
      setError(
        requestError instanceof Error
          ? requestError.message
          : 'Unable to submit the demo reading.',
      )
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <main className="app-shell">
      <header className="hero">
        <div>
          <p className="eyebrow">Road anomaly monitoring demo</p>
          <h1>RoadPulse</h1>
          <p className="hero-copy">
            Turn mobile motion readings into explainable road-anomaly candidates
            for human review.
          </p>
        </div>
        <div className="hero-actions">
          <button type="button" onClick={sendDemoReading} disabled={submitting}>
            {submitting ? 'Sending…' : 'Send demo reading'}
          </button>
          <button type="button" className="button-secondary" onClick={refresh}>
            Refresh
          </button>
        </div>
      </header>

      <section className="notice" aria-label="Prototype limitation">
        Prototype thresholds are not calibrated pothole detection. Vehicle,
        mounting, speed, and sensor quality can change the result.
      </section>

      <section className="summary-grid" aria-label="Reading summary">
        <SummaryCard label="Total readings" value={summary.total} />
        <SummaryCard label="Candidates" value={summary.anomalyCandidates} />
        <SummaryCard label="Medium" value={summary.medium} />
        <SummaryCard label="High" value={summary.high} />
      </section>

      <section className="panel">
        <div className="panel-heading">
          <div>
            <p className="eyebrow">Latest sensor data</p>
            <h2>Readings</h2>
          </div>
          <label className="filter-control">
            <input
              type="checkbox"
              checked={anomaliesOnly}
              onChange={(event) => setAnomaliesOnly(event.target.checked)}
            />
            Show anomaly candidates only
          </label>
        </div>

        {error && <p className="error-message">{error}</p>}
        {loading ? (
          <p className="state-message">Loading readings…</p>
        ) : readings.length === 0 ? (
          <div className="empty-state">
            <h3>No matching readings yet</h3>
            <p>
              Send a few demo readings. Some will remain normal and others will
              become anomaly candidates.
            </p>
          </div>
        ) : (
          <div className="table-scroll">
            <table>
              <thead>
                <tr>
                  <th>Time</th>
                  <th>Severity</th>
                  <th>Vertical acceleration</th>
                  <th>Speed</th>
                  <th>Location</th>
                  <th>Journey</th>
                </tr>
              </thead>
              <tbody>
                {readings.map((reading) => (
                  <tr key={reading.id}>
                    <td>{new Date(reading.recordedAt).toLocaleString()}</td>
                    <td>
                      <span className={`severity severity-${reading.severity.toLowerCase()}`}>
                        {severityLabel(reading.severity)}
                      </span>
                    </td>
                    <td>{reading.verticalAccelerationMps2.toFixed(1)} m/s²</td>
                    <td>{reading.speedKph === null ? '—' : `${reading.speedKph.toFixed(0)} km/h`}</td>
                    <td>
                      {formatCoordinate(reading.latitude)}, {' '}
                      {formatCoordinate(reading.longitude)}
                    </td>
                    <td>{reading.journeyId}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </section>
    </main>
  )
}

function SummaryCard({ label, value }: { label: string; value: number }) {
  return (
    <article className="summary-card">
      <span>{label}</span>
      <strong>{value}</strong>
    </article>
  )
}
