# Pötli – Full of Foods Website

Vegetarian restaurant & catering website for Pötli / SB Catering Solution, Pune.

## Pages
| File | Page |
|------|------|
| `index.html` | Homepage |
| `menu.html` | Full menu with filters |
| `buffet.html` | Unlimited buffet details + booking |
| `catering.html` | Outdoor catering / event enquiry |
| `book.html` | Central booking hub |
| `about.html` | About Pötli & SB Catering Solution |
| `contact.html` | Contact form & directions |
| `404.html` | Custom not-found page |

## Before You Deploy

1. **Replace phone numbers** if needed — search for `919158032002`, `919158042002`, `919158822002` in `js/main.js` and `js/layout.js`.
2. **Update domain** in `robots.txt` and `sitemap.xml` — replace `yourdomain.com` with your actual domain.
3. **Test on mobile** — open each page on a phone before going live.

## Deployment Options

### Option A – Netlify (Easiest, Free)
1. Go to [netlify.com](https://netlify.com) → Sign up / log in
2. Drag the entire `potli-website` folder onto the Netlify dashboard
3. Done — you get a free `*.netlify.app` URL instantly
4. Add a custom domain in Netlify settings (optional)

### Option B – cPanel / Hosting
1. Compress the folder as a ZIP
2. Upload via cPanel File Manager to `public_html`
3. Extract there — done

### Option C – GitHub Pages
1. Create a GitHub repo
2. Push all files to the `main` branch
3. Go to Settings → Pages → Source: `main` branch → `/root`
4. Your site will be at `https://yourusername.github.io/reponame`

## How Bookings Work
Every form (book table, buffet booking, catering enquiry, contact message) opens WhatsApp with a pre-filled message to your phone number. No server, no database needed. The customer just hits "Send" in WhatsApp.

- **Dining bookings** → sent to `91580 32002`
- **Catering enquiries** → sent to `91588 22002`
- **Contact messages** → sent to `91580 32002`

## Tech Stack
Pure HTML + CSS + Vanilla JS. No frameworks, no build step, no dependencies. Works offline after first load.
