const form = document.querySelector('#booking-form');
const result = document.querySelector('#result');
form.addEventListener('submit', async (event) => {
  event.preventDefault(); result.textContent = 'Creating your booking...'; result.className = '';
  const data = Object.fromEntries(new FormData(form));
  try {
    const response = await fetch('/api/bookings', {method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(data)});
    const booking = await response.json();
    if (!response.ok) throw new Error(booking.message || 'Please check your details and try again.');
    result.className = 'success';
    result.innerHTML = `Booking #${booking.id} confirmed. Use <a href="fare.html">Calculate Fare</a> to calculate the fare.`;
    form.reset();
  } catch (error) { result.className = 'error'; result.textContent = error.message; }
});
