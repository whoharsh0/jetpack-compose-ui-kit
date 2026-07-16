import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const ROOT = path.resolve(__dirname, '..');
const SVG_DIR = path.join(ROOT, 'composecraft/src/main/assets/svg');
const DRAWABLE_DIR = path.join(ROOT, 'composecraft/src/main/res/drawable');
const INDEX_KT = path.join(ROOT, 'composecraft/src/main/java/com/composecraft/ComposeCraftSvgIndex.kt');
const CATALOG_KT = path.join(ROOT, 'catalog/src/main/java/com/composecraft/catalog/data/SvgCatalog.kt');
const PY = path.join(__dirname, 'generate-svg-icons.py');

function parseIconsFromPython(text) {
  const icons = {};
  const lineRe = /^\s*"([^"]+)":\s*\("([^"]+)",\s*\[(.*)\]\),?\s*$/;
  for (const line of text.split('\n')) {
    const trimmed = line.trim();
    if (!trimmed.startsWith('"')) continue;
    const m = line.match(lineRe);
    if (!m) continue;
    const [, name, category, arrBody] = m;
    const paths = [];
    const pathRe = /"((?:[^"\\]|\\.)*)"/g;
    let pm;
    while ((pm = pathRe.exec(arrBody)) !== null) paths.push(pm[1]);
    icons[name] = { category, paths };
  }
  return icons;
}

function svgContent(name, paths) {
  const pathsXml = paths.map((p) => `  <path d="${p}"/>`).join('\n');
  const title = name.replace(/_/g, ' ').replace(/\b\w/g, (c) => c.toUpperCase());
  return `<?xml version="1.0" encoding="UTF-8"?>\n<svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" role="img" aria-label="${title}">\n${pathsXml}\n</svg>\n`;
}

function androidPath(pathD) {
  return pathD.replace(/ /g, ',').replace(/(\d)-/g, '$1,-');
}

function vectorDrawable(name, paths) {
  const body = paths
    .map(
      (p) =>
        `    <path\n        android:pathData="${androidPath(p)}"\n        android:strokeWidth="2"\n        android:strokeColor="#FF000000"\n        android:fillColor="@android:color/transparent"\n        android:strokeLineCap="round"\n        android:strokeLineJoin="round"/>`,
    )
    .join('\n');
  return `<?xml version="1.0" encoding="utf-8"?>\n<vector xmlns:android="http://schemas.android.com/apk/res/android"\n    android:width="24dp"\n    android:height="24dp"\n    android:viewportWidth="24"\n    android:viewportHeight="24">\n${body}\n</vector>\n`;
}

function main() {
  const py = fs.readFileSync(PY, 'utf8');
  const ICONS = parseIconsFromPython(py);
  const count = Object.keys(ICONS).length;
  if (count < 100) throw new Error(`Expected 100+ icons, got ${count}`);

  const categories = {};
  for (const [name, { category, paths }] of Object.entries(ICONS).sort()) {
    categories[category] = (categories[category] || 0) + 1;
    const catDir = path.join(SVG_DIR, category);
    fs.mkdirSync(catDir, { recursive: true });
    fs.mkdirSync(DRAWABLE_DIR, { recursive: true });
    fs.writeFileSync(path.join(catDir, `${name}.svg`), svgContent(name, paths));
    fs.writeFileSync(path.join(DRAWABLE_DIR, `cc_ic_${name}.xml`), vectorDrawable(name, paths));
  }

  const entries = Object.entries(ICONS)
    .sort(([a], [b]) => a.localeCompare(b))
    .map(
      ([name, { category }]) =>
        `        SvgIcon("${name}", "${category}", "cc_ic_${name}", R.drawable.cc_ic_${name}),`,
    )
    .join('\n');

  fs.writeFileSync(
    INDEX_KT,
    `package com.composecraft

import com.composecraft.ui.R

/** Index of ${count} precise SVG icons — search IDE: ComposeCraftSvgIndex */
object ComposeCraftSvgIndex {
    const val SVG_COUNT = ${count}

    data class SvgIcon(
        val id: String,
        val category: String,
        val drawableName: String,
        val drawableRes: Int,
    )

    val icons: List<SvgIcon> = listOf(
${entries}
    )

    val categories: List<String> = icons.map { it.category }.distinct().sorted()

    fun byCategory(category: String): List<SvgIcon> = icons.filter { it.category == category }

    fun find(id: String): SvgIcon? = icons.find { it.id == id }
}
`,
  );

  const catEntries = Object.entries(ICONS)
    .sort(([a], [b]) => a.localeCompare(b))
    .map(([name, { category }]) => {
      const label = name.replace(/_/g, ' ').replace(/\b\w/g, (c) => c.toUpperCase());
      return `        s("${name}", "${category}", "${label}", "${name}.svg"),`;
    })
    .join('\n');

  fs.writeFileSync(
    CATALOG_KT,
    `package com.composecraft.catalog.data

object SvgCatalog {
    val category = ComponentCategory(
        id = "svg_icons",
        title = "SVG Icons",
        description = "${count} precise 24×24 stroke icons as SVG + vector drawable",
        emoji = "🎨",
    )

    data class SvgAsset(
        val id: String,
        val categoryId: String,
        val name: String,
        val svgPath: String,
    )

    val assets: List<SvgAsset> = listOf(
${catEntries}
    )

    private fun s(id: String, cat: String, name: String, file: String) = SvgAsset(
        id = id,
        categoryId = cat,
        name = name,
        svgPath = "composecraft/src/main/assets/svg/\$cat/\$file",
    )
}
`,
  );

  console.log(`Generated ${count} SVG icons`);
  Object.entries(categories)
    .sort()
    .forEach(([c, n]) => console.log(`  ${c}: ${n}`));
}

main();
