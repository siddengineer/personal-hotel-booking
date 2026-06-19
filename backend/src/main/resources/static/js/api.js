/**
 * Potli Frontend API Client
 * Backend serves both frontend AND API on http://localhost:8080
 * Frontend pages: http://localhost:8080/index.html
 * API endpoints:  http://localhost:8080/api/...
 */

// Same origin - no need to specify host
const API_BASE = '/api';

// ── Generic fetch wrapper ──────────────────────────────
async function apiPost(endpoint, data) {
  try {
    const res = await fetch(`${API_BASE}${endpoint}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(data),
    });
    const json = await res.json();
    if (!res.ok) {
      throw new Error(json.message || `Request failed (${res.status})`);
    }
    return json;
  } catch (err) {
    console.warn('API call failed, falling back to WhatsApp only:', err.message);
    throw err;
  }
}

// ── Booking API ────────────────────────────────────────
async function submitBookingToAPI(payload) {
  return apiPost('/bookings', {
    customerName:    payload.name,
    phone:           payload.phone,
    email:           payload.email || null,
    bookingDate:     payload.date,
    timeSlot:        payload.timeSlot,
    guestCount:      parseInt(payload.guests),
    jainPreference:  payload.jainPreference,
    specialRequests: payload.notes || null,
  });
}

// ── Catering Enquiry API ───────────────────────────────
async function submitCateringToAPI(payload) {
  return apiPost('/catering-enquiries', {
    customerName:   payload.name,
    phone:          payload.phone,
    email:          payload.email || null,
    eventDate:      payload.date,
    occasionType:   payload.occasionType,
    guestRange:     payload.guestRange,
    venueAddress:   payload.venue || null,
    jainPreference: payload.jainPreference,
    requirements:   payload.notes || null,
  });
}

// ── Contact Message API ────────────────────────────────
async function submitContactToAPI(payload) {
  return apiPost('/contact', {
    name:    payload.name,
    phone:   payload.phone,
    email:   payload.email || null,
    subject: payload.subject,
    message: payload.message,
  });
}

// ── Track booking ──────────────────────────────────────
async function trackBooking(ref) {
  const res = await fetch(`${API_BASE}/bookings/reference/${ref}`);
  return res.json();
}

// ── Menu ───────────────────────────────────────────────
async function fetchMenuFromAPI() {
  const res = await fetch(`${API_BASE}/menu`);
  return res.json();
}

// ── Enum mappers ───────────────────────────────────────
const TIME_SLOT_MAP = {
  'Lunch (12:00 PM – 3:30 PM)': 'LUNCH',
  'Dinner (7:00 PM – 10:30 PM)': 'DINNER',
};
const JAIN_MAP_BUFFET = {
  'Not required':          'NOT_REQUIRED',
  'Yes – for all guests':  'ALL_GUESTS',
  'Yes – for some guests': 'SOME_GUESTS',
};
const JAIN_MAP_CATERING = {
  'Not required': 'NOT_REQUIRED',
  'Yes':          'YES',
  'Partially':    'PARTIALLY',
};
const OCCASION_MAP = {
  'Marriage Function':    'MARRIAGE_FUNCTION',
  'Reception Function':   'RECEPTION_FUNCTION',
  'Birthday Party':       'BIRTHDAY_PARTY',
  'Marriage Anniversary': 'MARRIAGE_ANNIVERSARY',
  'Kitty Party':          'KITTY_PARTY',
  'Opening Ceremony':     'OPENING_CEREMONY',
  'Corporate Event':      'CORPORATE_EVENT',
  'Other':                'OTHER',
};
const GUEST_RANGE_MAP = {
  'Under 50':  'UNDER_50',
  '50 – 100':  'RANGE_50_100',
  '100 – 200': 'RANGE_100_200',
  '200 – 500': 'RANGE_200_500',
  '500+':      'ABOVE_500',
};
