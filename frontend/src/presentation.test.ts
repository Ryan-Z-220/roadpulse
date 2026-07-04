import { describe, expect, it } from 'vitest'
import { severityLabel } from './presentation'

describe('severityLabel', () => {
  it('turns API severity values into readable labels', () => {
    expect(severityLabel('NORMAL')).toBe('Normal')
    expect(severityLabel('HIGH')).toBe('High')
  })
})
