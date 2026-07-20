import fs from "fs";
import path from "path";

const root = "composecraft/src/main/assets/svg";
const cats = fs
  .readdirSync(root)
  .filter((d) => fs.statSync(path.join(root, d)).isDirectory())
  .sort();

const icons = [];
for (const c of cats) {
  for (const f of fs
    .readdirSync(path.join(root, c))
    .filter((x) => x.endsWith(".svg"))
    .sort()) {
    icons.push({ c, f, p: path.join(root, c, f) });
  }
}

const cols = 14;
const cell = 56;
const pad = 16;
const labelH = 16;
const rows = Math.ceil(icons.length / cols);
const w = pad * 2 + cols * cell;
const h = pad * 2 + 48 + rows * (cell + labelH);

let body = "";
icons.forEach((ic, i) => {
  const col = i % cols;
  const row = Math.floor(i / cols);
  const x = pad + col * cell;
  const y = pad + 48 + row * (cell + labelH);
  const svg = fs.readFileSync(ic.p, "utf8");
  const inner = svg
    .replace(/<\?xml[^>]*>/, "")
    .replace(/<svg[^>]*>/, "")
    .replace(/<\/svg>/, "")
    .trim();
  const name = ic.f.replace(".svg", "");
  body += `<g transform="translate(${x},${y})">`;
  body += `<rect width="${cell - 4}" height="${cell - 8}" rx="8" fill="#fff" stroke="#e8e8e8"/>`;
  body += `<svg width="28" height="28" viewBox="0 0 24 24" x="12" y="8" fill="none" stroke="#111827" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">${inner}</svg>`;
  body += `<text x="${(cell - 4) / 2}" y="${cell + 4}" text-anchor="middle" font-family="ui-sans-serif,system-ui,sans-serif" font-size="7" fill="#6b7280">${name}</text>`;
  body += `</g>`;
});

const out = `<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 ${w} ${h}" role="img" aria-label="ComposeCraft 134 SVG icons">
  <rect width="100%" height="100%" fill="#f8fafc"/>
  <text x="${pad}" y="30" font-family="ui-sans-serif,system-ui,sans-serif" font-size="22" font-weight="700" fill="#0f172a">ComposeCraft — 134 SVG Icons</text>
  <text x="${pad}" y="48" font-family="ui-sans-serif,system-ui,sans-serif" font-size="12" fill="#64748b">assets/svg · res/drawable/cc_ic_* · CraftSvgIcon(iconId)</text>
  ${body}
</svg>
`;

fs.mkdirSync("docs/screenshots", { recursive: true });
fs.writeFileSync("docs/screenshots/svg-icons-sheet.svg", out);
console.log(`Wrote docs/screenshots/svg-icons-sheet.svg (${icons.length} icons, ${w}x${h})`);
