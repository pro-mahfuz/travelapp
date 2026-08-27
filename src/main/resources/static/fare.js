const form = document.querySelector('#fare-form');
const result = document.querySelector('#result');
form.addEventListener('submit', async (event) => {
  event.preventDefault();
  result.textContent = 'Calculating fare...'; result.className = '';
  const data = Object.fromEntries(new FormData(form));
  data.distanceKm = Number(data.distanceKm); data.pricePerKm = Number(data.pricePerKm);
  try {
    const response = await fetch('/api/fares/calculate-by-reference', {
      method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(data)
    });
    const fare = await response.json();
    if (!response.ok) throw new Error(fare.message || 'Please check the fare details.');
    result.className = 'success';
    result.innerHTML = `Booking reference ${fare.bookingReference}: <strong>$${Number(fare.totalFare).toFixed(2)}</strong>`;
  } catch (error) { result.className = 'error'; result.textContent = error.message; }
});
