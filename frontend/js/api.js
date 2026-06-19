/**
 * Potli Frontend API Client
 * Connects to Spring Boot backend at /api
 *
 * Usage: import this before main.js in any page that submits forms.
 * All form submissions now POST to the real backend AND open WhatsApp as fallback.
 */

const API_BASE = 'http://localhost:8080/api';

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
    return json; // { success, message, data, timestamp }
  } catch (err) {
    // Network error fallback — WhatsApp will still fire from the caller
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
    bookingDate:     payload.date,            // 'YYYY-MM-DD'
    timeSlot:        payload.timeSlot,        // 'LUNCH' | 'DINNER'
    guestCount:      parseInt(payload.guests),
    jainPreference:  payload.jainPreference,  // 'NOT_REQUIRED' | 'ALL_GUESTS' | 'SOME_GUESTS'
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
    occasionType:   payload.occasionType,    // 'MARRIAGE_FUNCTION' | 'BIRTHDAY_PARTY' etc.
    guestRange:     payload.guestRange,      // 'UNDER_50' | 'RANGE_50_100' etc.
    venueAddress:   payload.venue || null,
    jainPreference: payload.jainPreference,  // 'NOT_REQUIRED' | 'YES' | 'PARTIALLY'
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

// ── Track booking by reference ─────────────────────────
async function trackBooking(ref) {
  const res = await fetch(`${API_BASE}/bookings/reference/${ref}`);
  return res.json();
}

// ── Menu from API ──────────────────────────────────────
async function fetchMenuFromAPI() {
  const res = await fetch(`${API_BASE}/menu`);
  return res.json();
}

// ── Enum mappers (frontend label → backend enum) ───────
const TIME_SLOT_MAP = {
  'Lunch (12:00 PM – 3:30 PM)': 'LUNCH',
  'Dinner (7:00 PM – 10:30 PM)': 'DINNER',
};

const JAIN_MAP_BUFFET = {
  'Not required':              'NOT_REQUIRED',
  'Yes – for all guests':      'ALL_GUESTS',
  'Yes – for some guests':     'SOME_GUESTS',
};

const JAIN_MAP_CATERING = {
  'Not required': 'NOT_REQUIRED',
  'Yes':          'YES',
  'Partially':    'PARTIALLY',
};

const OCCASION_MAP = {
  'Marriage Function':   'MARRIAGE_FUNCTION',
  'Reception Function':  'RECEPTION_FUNCTION',
  'Birthday Party':      'BIRTHDAY_PARTY',
  'Marriage Anniversary':'MARRIAGE_ANNIVERSARY',
  'Kitty Party':         'KITTY_PARTY',
  'Opening Ceremony':    'OPENING_CEREMONY',
  'Corporate Event':     'CORPORATE_EVENT',
  'Other':               'OTHER',
};

const GUEST_RANGE_MAP = {
  'Under 50':    'UNDER_50',
  '50 – 100':    'RANGE_50_100',
  '100 – 200':   'RANGE_100_200',
  '200 – 500':   'RANGE_200_500',
  '500+':        'ABOVE_500',
};
