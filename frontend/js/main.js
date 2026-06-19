// ── Scroll reveal ──
function initReveal() {
  const els = document.querySelectorAll('.reveal');
  const io = new IntersectionObserver(entries => {
    entries.forEach(e => {
      if (e.isIntersecting) { e.target.classList.add('visible'); io.unobserve(e.target); }
    });
  }, { threshold: 0.12 });
  els.forEach(el => io.observe(el));
}

// ── Mobile nav ──
function initNav() {
  const toggle = document.getElementById('navToggle');
  const links  = document.getElementById('navLinks');
  if (toggle && links) {
    toggle.addEventListener('click', () => {
      const open = links.classList.toggle('open');
      toggle.setAttribute('aria-expanded', open);
    });
    links.querySelectorAll('a').forEach(a =>
      a.addEventListener('click', () => { links.classList.remove('open'); toggle.setAttribute('aria-expanded', false); })
    );
  }
  // Active link highlight
  const path = location.pathname.split('/').pop() || 'index.html';
  document.querySelectorAll('.nav-links a').forEach(a => {
    if (a.getAttribute('href') === path) a.classList.add('active');
  });

  // Navbar scroll shadow
  const navbar = document.querySelector('.navbar');
  if (navbar) {
    window.addEventListener('scroll', () => {
      navbar.style.boxShadow = window.scrollY > 10 ? '0 4px 24px rgba(0,0,0,0.6)' : 'none';
    }, { passive: true });
  }
}

// ── Toast ──
function showToast(msg, duration = 5000, type = 'success') {
  let toast = document.getElementById('globalToast');
  if (!toast) {
    toast = document.createElement('div');
    toast.id = 'globalToast';
    toast.className = 'toast';
    document.body.appendChild(toast);
  }
  const icon = type === 'error' ? '⚠️' : '✓';
  toast.innerHTML = `<span class="toast-icon">${icon}</span> ${msg}`;
  toast.style.borderColor = type === 'error' ? '#e05c5c' : 'var(--gold)';
  toast.classList.add('show');
  clearTimeout(toast._timer);
  toast._timer = setTimeout(() => toast.classList.remove('show'), duration);
}

// ── WhatsApp booking sender ──
// Primary number for dining/buffet bookings
const WA_DINING   = '919158032002';
// Primary number for catering enquiries
const WA_CATERING = '919158822002';

function sendWhatsApp(number, message) {
  const encoded = encodeURIComponent(message);
  window.open(`https://wa.me/${number}?text=${encoded}`, '_blank', 'noopener');
}

function buildBuffetMessage(data) {
  return `🍽️ *NEW TABLE BOOKING – Pötli*

👤 *Name:* ${data.name}
📞 *Phone:* ${data.phone}
📅 *Date:* ${data.date}
⏰ *Slot:* ${data.time}
👥 *Guests:* ${data.guests}
🟢 *Jain Food:* ${data.jain === 'no' ? 'Not required' : data.jain === 'all' ? 'Yes – for all guests' : 'Yes – for some guests'}
${data.notes ? `📝 *Notes:* ${data.notes}` : ''}

💰 *Est. Total:* ₹${parseInt(data.guests) * 379}* (GST extra)
🔖 *Ref:* ${data.ref}

_Booked via potli.in_`;
}

function buildCateringMessage(data) {
  return `🎪 *CATERING ENQUIRY – SB Catering / Pötli*

👤 *Name:* ${data.name}
📞 *Phone:* ${data.phone}
🎉 *Occasion:* ${data.occasion}
📅 *Event Date:* ${data.date}
👥 *Approx. Guests:* ${data.guests}
📍 *Venue:* ${data.venue || 'Not specified'}
🟢 *Jain Food:* ${data.jain || 'Not specified'}
${data.notes ? `📝 *Requirements:* ${data.notes}` : ''}

🔖 *Ref:* ${data.ref}

_Enquiry via potli.in_`;
}

function buildContactMessage(data) {
  return `📩 *WEBSITE MESSAGE – Pötli*

👤 *Name:* ${data.name}
📞 *Phone:* ${data.phone}
${data.email ? `📧 *Email:* ${data.email}` : ''}
📌 *Subject:* ${data.subject}
💬 *Message:* ${data.message}

_Sent via potli.in_`;
}

// ── Form validation helpers ──
function validatePhone(phone) { return /^[6-9][0-9]{9}$/.test(phone); }
function validateDate(date)  { return date && new Date(date) >= new Date(new Date().toDateString()); }

function fieldError(id, msg) {
  const el = document.getElementById(id);
  if (!el) return;
  el.style.borderColor = '#e05c5c';
  el.focus();
  showToast(msg, 4000, 'error');
  setTimeout(() => el.style.borderColor = '', 3000);
}

// ── Set min-date on all date inputs ──
function initDateInputs() {
  const today = new Date().toISOString().split('T')[0];
  document.querySelectorAll('input[type="date"]').forEach(el => { el.min = today; });
}

// ── Smooth counter animation for stat numbers ──
function animateCounters() {
  document.querySelectorAll('.stat-num[data-target]').forEach(el => {
    const target = parseInt(el.dataset.target);
    const prefix = el.dataset.prefix || '';
    const suffix = el.dataset.suffix || '';
    let current = 0;
    const step = Math.ceil(target / 40);
    const timer = setInterval(() => {
      current = Math.min(current + step, target);
      el.textContent = prefix + current + suffix;
      if (current >= target) clearInterval(timer);
    }, 30);
  });
}

// ── Init ──
document.addEventListener('DOMContentLoaded', () => {
  initNav();
  initReveal();
  initDateInputs();

  // Trigger counter animation when stats bar enters view
  const statsBar = document.querySelector('.stats-bar');
  if (statsBar) {
    const io = new IntersectionObserver(([e]) => {
      if (e.isIntersecting) { animateCounters(); io.disconnect(); }
    }, { threshold: 0.5 });
    io.observe(statsBar);
  }
});
