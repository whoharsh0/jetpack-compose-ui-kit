import fs from "fs";
import path from "path";

const root = "composecraft/src/main/assets/svg";

function loadIcon(cat, name) {
  const svg = fs.readFileSync(path.join(root, cat, `${name}.svg`), "utf8");
  return svg
    .replace(/<\?xml[^>]*>/, "")
    .replace(/<svg[^>]*>/, "")
    .replace(/<\/svg>/, "")
    .trim();
}

const featured = [
  ["navigation", "home"],
  ["actions", "search"],
  ["actions", "settings"],
  ["communication", "bell"],
  ["social", "heart"],
  ["social", "star"],
  ["commerce", "shopping_cart"],
  ["media", "play"],
  ["status", "check_circle"],
  ["user", "user"],
  ["files", "folder"],
  ["system", "sun"],
];

const cell = 72;
const pad = 24;
const w = pad * 2 + featured.length * cell;
const h = 140;

let body = "";
featured.forEach(([cat, name], i) => {
  const x = pad + i * cell;
  const inner = loadIcon(cat, name);
  body += `<g transform="translate(${x},36)">`;
  body += `<rect width="64" height="64" rx="16" fill="#ffffff" stroke="#e2e8f0"/>`;
  body += `<svg width="32" height="32" viewBox="0 0 24 24" x="16" y="16" fill="none" stroke="#0f172a" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">${inner}</svg>`;
  body += `<text x="32" y="84" text-anchor="middle" font-family="ui-sans-serif,system-ui,sans-serif" font-size="10" fill="#64748b">${name}</text>`;
  body += `</g>`;
});

const out = `<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 ${w} ${h}">
  <defs>
    <linearGradient id="bg" x1="0" y1="0" x2="1" y2="1">
      <stop offset="0%" stop-color="#f8fafc"/>
      <stop offset="100%" stop-color="#eef2ff"/>
    </linearGradient>
  </defs>
  <rect width="100%" height="100%" rx="12" fill="url(#bg)"/>
  <text x="${pad}" y="26" font-family="ui-sans-serif,system-ui,sans-serif" font-size="14" font-weight="700" fill="#0f172a">Featured icons · CraftSvgIcon(iconId = …)</text>
  ${body}
</svg>
`;

fs.writeFileSync("docs/screenshots/svg-icons-featured.svg", out);

// Catalogue map graphic
const map = `<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg" width="920" height="360" viewBox="0 0 920 360">
  <rect width="100%" height="100%" fill="#0b1220"/>
  <text x="32" y="48" font-family="ui-sans-serif,system-ui,sans-serif" font-size="28" font-weight="700" fill="#f8fafc">ComposeCraft Catalogue</text>
  <text x="32" y="78" font-family="ui-sans-serif,system-ui,sans-serif" font-size="14" fill="#94a3b8">./gradlew :catalog:installDebug  →  browse · search · copy snippets · SVG gallery</text>

  <g font-family="ui-sans-serif,system-ui,sans-serif">
    <rect x="32" y="110" width="200" height="100" rx="16" fill="#1e293b"/>
    <text x="52" y="150" font-size="32" font-weight="700" fill="#38bdf8">119</text>
    <text x="52" y="180" font-size="14" fill="#cbd5e1">UI components</text>

    <rect x="250" y="110" width="200" height="100" rx="16" fill="#1e293b"/>
    <text x="270" y="150" font-size="32" font-weight="700" fill="#34d399">134</text>
    <text x="270" y="180" font-size="14" fill="#cbd5e1">SVG icons</text>

    <rect x="468" y="110" width="200" height="100" rx="16" fill="#1e293b"/>
    <text x="488" y="150" font-size="32" font-weight="700" fill="#fbbf24">24</text>
    <text x="488" y="180" font-size="14" fill="#cbd5e1">screen templates</text>

    <rect x="686" y="110" width="200" height="100" rx="16" fill="#1e293b"/>
    <text x="706" y="150" font-size="32" font-weight="700" fill="#f472b6">100</text>
    <text x="706" y="180" font-size="14" fill="#cbd5e1">theme presets</text>

    <rect x="32" y="230" width="418" height="100" rx="16" fill="#1e293b"/>
    <text x="52" y="270" font-size="32" font-weight="700" fill="#a78bfa">180</text>
    <text x="52" y="300" font-size="14" fill="#cbd5e1">core utilities · ComposeCraftUtilitiesIndex</text>

    <rect x="468" y="230" width="418" height="100" rx="16" fill="#1e293b"/>
    <text x="488" y="270" font-size="18" font-weight="700" fill="#f8fafc">Access</text>
    <text x="488" y="298" font-size="13" fill="#94a3b8">catalog app · sample app · JitPack · CATALOGUE.md</text>
    <text x="488" y="320" font-size="13" fill="#64748b">IDE: ComposeCraftIndex / ComposeCraftSvgIndex</text>
  </g>
</svg>
`;
fs.writeFileSync("docs/screenshots/catalogue-overview.svg", map);
console.log("Wrote featured icons + catalogue overview");
