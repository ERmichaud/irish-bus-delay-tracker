//import { useState } from 'react'

import './App.css'


function App() {
    /*
  const [delay, setDelay] = useState(null);
  const [predictions, setPredictions] = useState(null)
  const [route, setRoute] = useState('');

  async function handleRefresh() {
      const response = await fetch('/api/delays')
      const data = await response.json()

      setDelay(data.averagePredictedDelayMinutes)
      setPredictions(data.totalPredictions)

  }
  async function handleSearch() {
      const response = await fetch(`/api/delays?route=${route}`)
      const data = await response.json()

      setDelay(data.averagePredictedDelayMinutes)
      setPredictions(data.totalPredictions)
  } */
    /*
  return (
      <div>
        <h1>Irish Bus Delay Tracker</h1>
        <p>Average predicted bus delay across Ireland</p>
        <p>Average Delay: {delay ?? 'N/A'} minutes</p>
        <p>Number of predictions: {predictions ?? 'N/A'}</p>
        <button
            type='button'
            onClick={handleRefresh}
        >Refresh</button>
        <form>
          <label>
            <input
                type="text"
                placeholder="Enter bus route"
                value={route}
                onChange={event => setRoute(event.target.value)}
            />
            <button
                type='button'
                onClick={handleSearch}
            >Search</button>
          </label>
        </form>
      </div>
  ) */
    return (
        <main>
            <h1>Irish Bus Delay Tracker</h1>
        </main>
    )
}

export default App
