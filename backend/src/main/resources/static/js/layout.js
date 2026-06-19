const NAV_HTML = `
<nav class="navbar" role="navigation" aria-label="Main navigation">
  <a href="index.html" class="nav-logo" aria-label="Pötli Home">Pötli<span>full of foods</span></a>
  <ul class="nav-links" id="navLinks" role="list">
    <li><a href="index.html">Home</a></li>
    <li><a href="menu.html">Menu</a></li>
    <li><a href="buffet.html">Buffet</a></li>
    <li><a href="catering.html">Catering</a></li>
    <li><a href="about.html">About</a></li>
    <li><a href="contact.html">Contact</a></li>
    <li><a href="book.html" class="nav-cta">Book Now</a></li>
  </ul>
  <button class="hamburger" id="navToggle" aria-label="Toggle menu" aria-expanded="false">
    <span></span><span></span><span></span>
  </button>
</nav>`;

const FOOTER_HTML = `
<footer role="contentinfo">
  <div class="footer-grid">
    <div class="footer-brand">
      <span class="nav-logo">Pötli</span>
      <p class="footer-desc">A full-of-foods dining experience in the heart of Pune. Premium vegetarian buffets, outdoor catering for every occasion, and dedicated Jain food available.</p>
      <div class="footer-contact-item"><span class="icon" aria-hidden="true">📍</span><span>Majestique Memories, Tarawade Vasti, Mohammadwadi, Pune – 411060</span></div>
      <div class="footer-contact-item"><span class="icon" aria-hidden="true">📞</span><span><a href="tel:+919158032002" style="color:var(--gold);">91580 32002</a> &nbsp;|&nbsp; <a href="tel:+919158042002" style="color:var(--gold);">91580 42002</a></span></div>
      <div class="footer-contact-item"><span class="icon" aria-hidden="true">💬</span><span><a href="https://wa.me/919158032002" target="_blank" rel="noopener" style="color:var(--gold);">WhatsApp Us</a></span></div>
      <div class="footer-contact-item"><span class="icon" aria-hidden="true">🕐</span><span>Open daily: 11 AM – 11 PM</span></div>
    </div>
    <div class="footer-col">
      <h4>Quick Links</h4>
      <ul>
        <li><a href="index.html">Home</a></li>
        <li><a href="menu.html">Full Menu</a></li>
        <li><a href="buffet.html">Buffet</a></li>
        <li><a href="catering.html">Catering</a></li>
        <li><a href="about.html">About Us</a></li>
        <li><a href="book.html">Book a Table</a></li>
      </ul>
    </div>
    <div class="footer-col">
      <h4>Services</h4>
      <ul>
        <li><a href="buffet.html">Unlimited Buffet</a></li>
        <li><a href="catering.html">Outdoor Catering</a></li>
        <li><a href="catering.html">Meal Boxes</a></li>
        <li><a href="catering.html">Marriage Functions</a></li>
        <li><a href="catering.html">Birthday Parties</a></li>
        <li><a href="catering.html">Kitty Parties</a></li>
      </ul>
    </div>
    <div class="footer-col">
      <h4>Contact</h4>
      <ul>
        <li><a href="tel:+919158032002">Dining: 91580 32002</a></li>
        <li><a href="tel:+919158822002">Catering: 91588 22002</a></li>
        <li><a href="https://wa.me/919158032002" target="_blank" rel="noopener">WhatsApp</a></li>
        <li><a href="contact.html">Send a Message</a></li>
        <li><a href="https://maps.google.com/?q=Majestique+Memories+Mohammadwadi+Pune" target="_blank" rel="noopener">Get Directions</a></li>
      </ul>
    </div>
  </div>
  <div class="footer-bottom">
    <p>© 2026 Pötli – Full of Foods. All rights reserved.</p>
    <span class="jain-badge">🟢 Jain Food Available</span>
    <p style="font-size:0.78rem;color:var(--muted);">SB Catering Solution · Pune</p>
  </div>
</footer>`;

function injectLayout() {
  const navEl  = document.getElementById('nav-placeholder');
  const footEl = document.getElementById('footer-placeholder');
  if (navEl)  navEl.outerHTML  = NAV_HTML;
  if (footEl) footEl.outerHTML = FOOTER_HTML;
}

document.addEventListener('DOMContentLoaded', injectLayout);

// ── Floating WhatsApp button & Back-to-top (injected on every page) ──
function injectFloatingUI() {
  // WhatsApp button
  const wa = document.createElement('a');
  wa.href = 'https://wa.me/919158032002?text=' + encodeURIComponent('Hi! I found you on your website. I'd like to enquire about Pötli.');
  wa.target = '_blank';
  wa.rel = 'noopener';
  wa.className = 'wa-float';
  wa.setAttribute('aria-label', 'Chat on WhatsApp');
  wa.innerHTML = `
    <svg viewBox="0 0 32 32" xmlns="http://www.w3.org/2000/svg">
      <path d="M16 0C7.163 0 0 7.163 0 16c0 2.822.736 5.469 2.027 7.773L0 32l8.437-2.012A15.93 15.93 0 0016 32c8.837 0 16-7.163 16-16S24.837 0 16 0zm0 29.333a13.27 13.27 0 01-6.773-1.853l-.485-.288-5.009 1.195 1.22-4.872-.317-.499A13.265 13.265 0 012.667 16C2.667 8.637 8.637 2.667 16 2.667S29.333 8.637 29.333 16 23.363 29.333 16 29.333zm7.307-9.907c-.4-.2-2.368-1.168-2.735-1.301-.367-.133-.634-.2-.901.2-.267.4-1.034 1.301-1.268 1.568-.233.267-.467.3-.867.1-.4-.2-1.688-.622-3.215-1.984-1.188-1.06-1.99-2.369-2.223-2.769-.233-.4-.025-.616.175-.815.18-.18.4-.467.6-.7.2-.233.267-.4.4-.667.133-.267.067-.5-.033-.7-.1-.2-.9-2.168-1.234-2.968-.325-.778-.655-.673-.9-.686l-.767-.013c-.267 0-.7.1-1.067.5s-1.4 1.368-1.4 3.334 1.434 3.867 1.634 4.134c.2.267 2.823 4.31 6.839 6.042.956.413 1.702.66 2.283.844.959.305 1.833.262 2.523.159.769-.115 2.368-.968 2.702-1.902.333-.934.333-1.734.233-1.902-.1-.167-.367-.267-.767-.467z"/>
    </svg>
    <span class="wa-tooltip">Chat on WhatsApp</span>`;
  document.body.appendChild(wa);

  // Back to top
  const btt = document.createElement('a');
  btt.href = '#';
  btt.className = 'back-top';
  btt.setAttribute('aria-label', 'Back to top');
  btt.textContent = '↑';
  btt.addEventListener('click', e => { e.preventDefault(); window.scrollTo({ top: 0, behavior: 'smooth' }); });
  document.body.appendChild(btt);
  window.addEventListener('scroll', () => {
    btt.classList.toggle('visible', window.scrollY > 400);
  }, { passive: true });

  // Cookie banner
  if (!localStorage.getItem('cookieConsent')) {
    const cb = document.createElement('div');
    cb.className = 'cookie-banner';
    cb.id = 'cookieBanner';
    cb.innerHTML = `
      <p class="cookie-text">🍪 We use cookies to improve your experience. By continuing, you agree to our use of cookies. <a href="#">Privacy Policy</a></p>
      <div class="cookie-btns">
        <button class="cookie-btn decline" onclick="setCookie('declined')">Decline</button>
        <button class="cookie-btn accept" onclick="setCookie('accepted')">Accept</button>
      </div>`;
    document.body.appendChild(cb);
  }
}

function setCookie(val) {
  localStorage.setItem('cookieConsent', val);
  const cb = document.getElementById('cookieBanner');
  if (cb) cb.classList.add('hidden');
  setTimeout(() => cb && cb.remove(), 400);
}

document.addEventListener('DOMContentLoaded', injectFloatingUI);
