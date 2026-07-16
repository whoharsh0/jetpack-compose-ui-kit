#!/usr/bin/env python3
"""Generate 120+ precise ComposeCraft SVG icons + Android vector drawables + Kotlin index."""
from __future__ import annotations
import os
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SVG_DIR = ROOT / "composecraft" / "src" / "main" / "assets" / "svg"
DRAWABLE_DIR = ROOT / "composecraft" / "src" / "main" / "res" / "drawable"
INDEX_KT = ROOT / "composecraft" / "src" / "main" / "java" / "com" / "composecraft" / "ComposeCraftSvgIndex.kt"
CATALOG_KT = ROOT / "catalog" / "src" / "main" / "java" / "com" / "composecraft" / "catalog" / "data" / "SvgCatalog.kt"

# Each icon: (category, [path_d, ...], optional [(type, attrs)])
# Paths use 24x24 viewBox, 2px stroke, round caps — Feather/Lucide-compatible geometry (MIT-style precision)
ICONS: dict[str, tuple[str, list[str]]] = {
    # Navigation (12)
    "home": ("navigation", ["M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z", "M9 22V12h6v10"]),
    "menu": ("navigation", ["M3 12h18", "M3 6h18", "M3 18h18"]),
    "close": ("navigation", ["M18 6L6 18", "M6 6l12 12"]),
    "chevron_left": ("navigation", ["M15 18l-6-6 6-6"]),
    "chevron_right": ("navigation", ["M9 18l6-6-6-6"]),
    "chevron_up": ("navigation", ["M18 15l-6-6-6 6"]),
    "chevron_down": ("navigation", ["M6 9l6 6 6-6"]),
    "arrow_left": ("navigation", ["M19 12H5", "M12 19l-7-7 7-7"]),
    "arrow_right": ("navigation", ["M5 12h14", "M12 5l7 7-7 7"]),
    "arrow_up": ("navigation", ["M12 19V5", "M5 12l7-7 7 7"]),
    "arrow_down": ("navigation", ["M12 5v14", "M19 12l-7 7-7-7"]),
    "external_link": ("navigation", ["M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6", "M15 3h6v6", "M10 14L21 3"]),
    # Actions (18)
    "search": ("actions", ["M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16z", "M21 21l-4.35-4.35"]),
    "plus": ("actions", ["M12 5v14", "M5 12h14"]),
    "minus": ("actions", ["M5 12h14"]),
    "edit": ("actions", ["M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7", "M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"]),
    "trash": ("actions", ["M3 6h18", "M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"]),
    "save": ("actions", ["M19 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h11l5 5v11a2 2 0 0 1-2 2z", "M17 21v-8H7v8", "M7 3v5h8"]),
    "share": ("actions", ["M4 12v8a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-8", "M16 6l-4-4-4 4", "M12 2v13"]),
    "copy": ("actions", ["M20 9h-9a2 2 0 0 0-2 2v9a2 2 0 0 0 2 2h9a2 2 0 0 0 2-2v-9a2 2 0 0 0-2-2z", "M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"]),
    "download": ("actions", ["M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4", "M7 10l5 5 5-5", "M12 15V3"]),
    "upload": ("actions", ["M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4", "M17 8l-5-5-5 5", "M12 3v12"]),
    "filter": ("actions", ["M22 3H2l8 9.46V19l4 2v-8.54L22 3z"]),
    "sort_asc": ("actions", ["M11 12h4", "M11 16h7", "M11 8h10", "M7 20V4", "M3 16l4 4 4-4"]),
    "sort_desc": ("actions", ["M11 12h10", "M11 16h7", "M11 8h4", "M7 4v16", "M3 8l4-4 4 4"]),
    "refresh": ("actions", ["M23 4v6h-6", "M1 20v-6h6", "M3.51 9a9 9 0 0 1 14.85-3.36L23 10M1 14l4.64 4.36A9 9 0 0 0 20.49 15"]),
    "settings": ("actions", ["M12 15a3 3 0 1 0 0-6 3 3 0 0 0 0 6z", "M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1-2.83 2.83l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-4 0v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83-2.83l.06-.06A1.65 1.65 0 0 0 4.68 15a1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1 0-4h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 2.83-2.83l.06.06A1.65 1.65 0 0 0 9 4.68a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 4 0v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 2.83l-.06.06A1.65 1.65 0 0 0 19.4 9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 0 4h-.09a1.65 1.65 0 0 0-1.51 1z"]),
    "more_horizontal": ("actions", ["M12 12h.01", "M19 12h.01", "M5 12h.01"]),
    "more_vertical": ("actions", ["M12 12h.01", "M12 5h.01", "M12 19h.01"]),
    "zoom_in": ("actions", ["M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16z", "M21 21l-4.35-4.35", "M11 8v6", "M8 11h6"]),
    "zoom_out": ("actions", ["M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16z", "M21 21l-4.35-4.35", "M8 11h6"]),
    # Communication (10)
    "mail": ("communication", ["M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z", "M22 6l-10 7L2 6"]),
    "message_circle": ("communication", ["M21 11.5a8.38 8.38 0 0 1-.9 3.8 8.5 8.5 0 0 1-7.6 4.7 8.38 8.38 0 0 1-3.8-.9L3 21l1.9-5.7a8.38 8.38 0 0 1-.9-3.8 8.5 8.5 0 0 1 4.7-7.6 8.38 8.38 0 0 1 3.8-.9h.5a8.48 8.48 0 0 1 8 8v.5z"]),
    "message_square": ("communication", ["M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"]),
    "phone": ("communication", ["M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"]),
    "phone_call": ("communication", ["M15.05 5A5 5 0 0 1 19 8.94M15.05 1A9 9 0 0 1 23 8.94", "M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72c.127.96.361 1.903.7 2.81a2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0 1 22 16.92z"]),
    "video": ("communication", ["M23 7l-7 5 7 5V7z", "M16 5H3a2 2 0 0 0-2 2v10a2 2 0 0 0 2 2h13a2 2 0 0 0 2-2V7a2 2 0 0 0-2-2z"]),
    "bell": ("communication", ["M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9", "M13.73 21a2 2 0 0 1-3.46 0"]),
    "bell_off": ("communication", ["M13.73 21a2 2 0 0 1-3.46 0", "M18.63 13A17.89 17.89 0 0 1 18 8", "M6.26 6.26A5.86 5.86 0 0 0 6 8c0 7-3 9-3 9h14", "M18 8a6 6 0 0 0-9.33-5", "M1 1l22 22"]),
    "send": ("communication", ["M22 2L11 13", "M22 2l-7 20-4-9-9-4 20-7z"]),
    "at_sign": ("communication", ["M16 8a6 6 0 1 1-12 0 6 6 0 0 1 12 0z", "M16 8v5a3 3 0 0 0 6 0v-1a10 10 0 1 0-3.92 7.94"]),
    # Media (12)
    "play": ("media", ["M5 3l14 9-14 9V3z"]),
    "pause": ("media", ["M6 4h4v16H6V4z", "M14 4h4v16h-4V4z"]),
    "stop": ("media", ["M6 6h12v12H6V6z"]),
    "skip_back": ("media", ["M19 20L9 12l10-8v16z", "M5 19V5"]),
    "skip_forward": ("media", ["M5 4l10 8-10 8V4z", "M19 5v14"]),
    "volume": ("media", ["M11 5L6 9H2v6h4l5 4V5z", "M19.07 4.93a10 10 0 0 1 0 14.14", "M15.54 8.46a5 5 0 0 1 0 7.07"]),
    "volume_x": ("media", ["M11 5L6 9H2v6h4l5 4V5z", "M23 9l-6 6", "M17 9l6 6"]),
    "mic": ("media", ["M12 1a3 3 0 0 0-3 3v8a3 3 0 0 0 6 0V4a3 3 0 0 0-3-3z", "M19 10v2a7 7 0 0 1-14 0v-2", "M12 19v4", "M8 23h8"]),
    "mic_off": ("media", ["M1 1l22 22", "M9 9v3a3 3 0 0 0 5.12 2.12M15 9.34V4a3 3 0 0 0-5.94-.6", "M17 16.95A7 7 0 0 1 5 12v-2m14 0v2a7 7 0 0 1-.11 1.23", "M12 19v4", "M8 23h8"]),
    "camera": ("media", ["M23 19a2 2 0 0 1-2 2H3a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h4l2-3h6l2 3h4a2 2 0 0 1 2 2z", "M12 17a4 4 0 1 0 0-8 4 4 0 0 0 0 8z"]),
    "image": ("media", ["M21 19V5a2 2 0 0 0-2-2H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2z", "M8.5 13.5l2.5 3 3.5-4.5 4.5 6H5l3.5-4.5z", "M8.5 10a1.5 1.5 0 1 0 0-3 1.5 1.5 0 0 0 0 3z"]),
    "film": ("media", ["M19 2H5a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V4a2 2 0 0 0-2-2z", "M7 2v20", "M17 2v20", "M2 12h20", "M2 7h5", "M2 17h5", "M17 17h5", "M17 7h5"]),
    # User (10)
    "user": ("user", ["M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2", "M12 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8z"]),
    "users": ("user", ["M17 21v-2a4 4 0 0 0-3-3.87", "M9 21v-2a4 4 0 0 1 3-3.87", "M16 3.13a4 4 0 0 1 0 7.75", "M8 3.13a4 4 0 0 0 0 7.75", "M12 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8z"]),
    "user_plus": ("user", ["M16 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2", "M8.5 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8z", "M20 8v6", "M23 11h-6"]),
    "user_minus": ("user", ["M16 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2", "M8.5 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8z", "M23 11h-6"]),
    "user_check": ("user", ["M16 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2", "M8.5 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8z", "M17 11l2 2 4-4"]),
    "log_in": ("user", ["M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4", "M10 17l5-5-5-5", "M15 12H3"]),
    "log_out": ("user", ["M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4", "M16 17l5-5-5-5", "M21 12H9"]),
    "lock": ("user", ["M19 11H5a2 2 0 0 0-2 2v7a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7a2 2 0 0 0-2-2z", "M7 11V7a5 5 0 0 1 10 0v4"]),
    "unlock": ("user", ["M7 11V7a5 5 0 0 1 9.9-1", "M19 11H5a2 2 0 0 0-2 2v7a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7a2 2 0 0 0-2-2z"]),
    "shield": ("user", ["M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"]),
    # Files (10)
    "file": ("files", ["M13 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V9z", "M13 2v7h7"]),
    "file_text": ("files", ["M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z", "M14 2v6h6", "M16 13H8", "M16 17H8", "M10 9H8"]),
    "file_plus": ("files", ["M14 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V8z", "M14 2v6h6", "M12 18v-6", "M9 15h6"]),
    "folder": ("files", ["M22 19a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h5l2 3h9a2 2 0 0 1 2 2z"]),
    "folder_open": ("files", ["M5 19a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2h4l2 2h4a2 2 0 0 1 2 2v1", "M5 19h14a2 2 0 0 0 2-2v-5H5v5z"]),
    "clipboard": ("files", ["M16 4h2a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2h2", "M15 2H9a1 1 0 0 0-1 1v2a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V3a1 1 0 0 0-1-1z"]),
    "link": ("files", ["M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71", "M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71"]),
    "link_2": ("files", ["M15 7h3a5 5 0 0 1 0 10h-3m-6 0H6a5 5 0 0 1 0-10h3", "M8 12h8"]),
    "paperclip": ("files", ["M21.44 11.05l-9.19 9.19a6 6 0 0 1-8.49-8.49l9.19-9.19a4 4 0 0 1 5.66 5.66l-9.2 9.19a2 2 0 0 1-2.83-2.83l8.49-8.48"]),
    "archive": ("files", ["M21 8v13H3V8", "M1 3h22v5H1z", "M10 12h4"]),
    # Commerce (10)
    "shopping_cart": ("commerce", ["M6 6h15l-1.5 9H8.5L6 6z", "M6 6l-2-2H1", "M9 21a1 1 0 1 0 0-2 1 1 0 0 0 0 2z", "M18 21a1 1 0 1 0 0-2 1 1 0 0 0 0 2z"]),
    "shopping_bag": ("commerce", ["M6 2L3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4z", "M3 6h18", "M16 10a4 4 0 0 1-8 0"]),
    "credit_card": ("commerce", ["M21 4H3a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h18a2 2 0 0 0 2-2V6a2 2 0 0 0-2-2z", "M1 10h22"]),
    "wallet": ("commerce", ["M21 12V7H5a2 2 0 0 1 0-4h14v4", "M3 5v14a2 2 0 0 0 2 2h16v-5", "M18 12a2 2 0 0 0 0 4h4v-4h-4z"]),
    "tag": ("commerce", ["M20.59 13.41l-7.17 7.17a2 2 0 0 1-2.83 0L2 12V2h10l8.59 8.59a2 2 0 0 1 0 2.82z", "M7 7h.01"]),
    "tags": ("commerce", ["M20.59 13.41l-7.17 7.17a2 2 0 0 1-2.83 0L2 12V2h10l8.59 8.59a2 2 0 0 1 0 2.82z", "M7 7h.01", "M14 7h.01"]),
    "gift": ("commerce", ["M20 12v10H4V12", "M2 7h20v5H2z", "M12 22V7", "M12 7H7.5a2.5 2.5 0 0 1 0-5C11 2 12 7 12 7z", "M12 7h4.5a2.5 2.5 0 0 0 0-5C13 2 12 7 12 7z"]),
    "percent": ("commerce", ["M19 5L5 19", "M6.5 9a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5z", "M17.5 20a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5z"]),
    "dollar_sign": ("commerce", ["M12 1v22", "M17 5H9.5a3.5 3.5 0 0 0 0 7h5a3.5 3.5 0 0 1 0 7H6"]),
    "receipt": ("commerce", ["M4 2v20l2-1 2 1 2-1 2 1 2-1 2 1 2-1 2 1V2l-2 1-2-1-2 1-2-1-2 1-2-1-2 1-2-1z", "M16 8H8", "M16 12H8", "M16 16H8"]),
    # Social (8)
    "heart": ("social", ["M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"]),
    "star": ("social", ["M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"]),
    "bookmark": ("social", ["M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z"]),
    "thumbs_up": ("social", ["M14 9V5a3 3 0 0 0-3-3l-4 9v11h11.28a2 2 0 0 0 2-1.7l1.38-9a2 2 0 0 0-2-2.3H14z", "M7 22H4a2 2 0 0 1-2-2v-7a2 2 0 0 1 2-2h3"]),
    "thumbs_down": ("social", ["M10 15v4a3 3 0 0 0 3 3l4-9V2H5.72a2 2 0 0 0-2 1.7l-1.38 9a2 2 0 0 0 2 2.3H10z", "M17 2h3a2 2 0 0 1 2 2v7a2 2 0 0 1-2 2h-3"]),
    "award": ("social", ["M12 15l-2 5 2-1 2 1-2-5z", "M8.21 13.89L7 23l5-3 5 3-1.21-9.12", "M12 15a7 7 0 1 0 0-14 7 7 0 0 0 0 14z"]),
    "flag": ("social", ["M4 15s1-1 4-1 5 2 8 2 4-1 4-1V3s-1 1-4 1-5-2-8-2-4 1-4 1z", "M4 22v-7"]),
    "globe": ("social", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M2 12h20", "M12 2a15.3 15.3 0 0 1 4 10 15.3 15.3 0 0 1-4 10 15.3 15.3 0 0 1-4-10 15.3 15.3 0 0 1 4-10z"]),
    # Status (12)
    "check": ("status", ["M20 6L9 17l-5-5"]),
    "check_circle": ("status", ["M22 11.08V12a10 10 0 1 1-5.93-9.14", "M22 4L12 14.01l-3-3"]),
    "x": ("status", ["M18 6L6 18", "M6 6l12 12"]),
    "x_circle": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M15 9l-6 6", "M9 9l6 6"]),
    "alert_circle": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M12 8v4", "M12 16h.01"]),
    "alert_triangle": ("status", ["M10.29 3.86L1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0z", "M12 9v4", "M12 17h.01"]),
    "info": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M12 16v-4", "M12 8h.01"]),
    "help_circle": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M9.09 9a3 3 0 0 1 5.83 1c0 2-3 3-3 3", "M12 17h.01"]),
    "plus_circle": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M12 8v8", "M8 12h8"]),
    "minus_circle": ("status", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M8 12h8"]),
    "eye": ("status", ["M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z", "M12 15a3 3 0 1 0 0-6 3 3 0 0 0 0 6z"]),
    "eye_off": ("status", ["M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19m-6.72-1.07a3 3 0 1 1-4.24-4.24", "M1 1l22 22"]),
    # System (12)
    "calendar": ("system", ["M19 4H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6a2 2 0 0 0-2-2z", "M16 2v4", "M8 2v4", "M3 10h18"]),
    "clock": ("system", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M12 6v6l4 2"]),
    "map_pin": ("system", ["M21 10c0 7-9 13-9 13s-9-6-9-13a9 9 0 0 1 18 0z", "M12 13a3 3 0 1 0 0-6 3 3 0 0 0 0 6z"]),
    "navigation": ("system", ["M3 11l19-9-9 19-2-8-8-2z"]),
    "compass": ("system", ["M12 22a10 10 0 1 0 0-20 10 10 0 0 0 0 20z", "M16.24 7.76l-2.12 6.36-6.36 2.12 2.12-6.36 6.36-2.12z"]),
    "sun": ("system", ["M12 1v2", "M12 21v2", "M4.22 4.22l1.42 1.42", "M18.36 18.36l1.42 1.42", "M1 12h2", "M21 12h2", "M4.22 19.78l1.42-1.42", "M18.36 5.64l1.42-1.42", "M12 17a5 5 0 1 0 0-10 5 5 0 0 0 0 10z"]),
    "moon": ("system", ["M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"]),
    "cloud": ("system", ["M18 10h-1.26A8 8 0 1 0 9 20h9a5 5 0 0 0 0-10z"]),
    "wifi": ("system", ["M5 12.55a11 11 0 0 1 14.08 0", "M1.42 9a16 16 0 0 1 21.16 0", "M8.53 16.11a6 6 0 0 1 6.95 0", "M12 20h.01"]),
    "wifi_off": ("system", ["M1 1l22 22", "M16.72 11.06A10.94 10.94 0 0 1 19 12.55", "M5 12.55a10.94 10.94 0 0 1 5.17-2.39", "M10.71 5.05A16 16 0 0 1 22.58 9", "M1.42 9a15.91 15.91 0 0 1 4.7-2.88", "M8.53 16.11a6 6 0 0 1 6.95 0", "M12 20h.01"]),
    "bluetooth": ("system", ["M6.5 6.5l11 11L12 23V1l5.5 5.5-11 11"]),
    "battery": ("system", ["M5 7v10a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V7a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2z", "M23 10v4", "M7 10h10v4H7z"]),
    # Data (9)
    "bar_chart": ("data", ["M12 20V10", "M18 20V4", "M6 20v-4"]),
    "bar_chart_2": ("data", ["M18 20V10", "M12 20V4", "M6 20v-6"]),
    "pie_chart": ("data", ["M21.21 15.89A10 10 0 1 1 8 2.83", "M22 12A10 10 0 0 0 12 2v10z"]),
    "trending_up": ("data", ["M23 6l-9.5 9.5-5-5L1 18", "M17 6h6v6"]),
    "trending_down": ("data", ["M23 18l-9.5-9.5-5 5L1 6", "M17 18h6v-6"]),
    "activity": ("data", ["M22 12h-4l-3 9L9 3l-3 9H2"]),
    "database": ("data", ["M12 2C6.48 2 2 4.02 2 6.5S6.48 11 12 11s10-2.02 10-4.5S17.52 2 12 2z", "M2 6.5v11C2 19.98 6.48 22 12 22s10-2.02 10-4.5v-11", "M2 12c0 2.48 4.48 4.5 10 4.5s10-2.02 10-4.5"]),
    "server": ("data", ["M22 12H2", "M5.45 5.11L2 12v6a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-6l-3.45-6.89A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z", "M6 18h.01", "M6 14h.01", "M6 10h.01"]),
    "cpu": ("data", ["M9 2v2", "M15 2v2", "M9 20v2", "M15 20v2", "M4 9H2", "M4 15H2", "M22 9h-2", "M22 15h-2", "M15 9h-2v2h2V9z", "M11 13h2v2h-2v-2z", "M9 15H7v2h2v-2z", "M15 15h-2v2h2v-2z", "M7 9H5v2h2V9z", "M17 9h-2v2h2V9z", "M7 5h10a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2z"]),
    # Tools (10)
    "tool": ("tools", ["M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"]),
    "wrench": ("tools", ["M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"]),
    "scissors": ("tools", ["M6 6a3 3 0 1 0 0 6 3 3 0 0 0 0-6z", "M6 18a3 3 0 1 0 0-6 3 3 0 0 0 0 6z", "M20 4L8.12 15.88", "M14.47 14.48L20 20", "M8.12 8.12L12 12"]),
    "pen": ("tools", ["M12 19l7-7 3 3-7 7-3-3z", "M18 13l-1.5-7.5L2 2l3.5 14.5L13 18l5-5z", "M2 2l7.586 7.586", "M11 11l2 2"]),
    "code": ("tools", ["M16 18l6-6-6-6", "M8 6l-6 6 6 6"]),
    "terminal": ("tools", ["M4 17l6-6-6-6", "M12 19h8"]),
    "layout": ("tools", ["M3 3h18v18H3V3z", "M3 9h18", "M9 21V9"]),
    "grid": ("tools", ["M3 3h7v7H3V3z", "M14 3h7v7h-7V3z", "M14 14h7v7h-7v-7z", "M3 14h7v7H3v-7z"]),
    "list": ("tools", ["M8 6h13", "M8 12h13", "M8 18h13", "M3 6h.01", "M3 12h.01", "M3 18h.01"]),
    "layers": ("tools", ["M12 2L2 7l10 5 10-5-10-5z", "M2 17l10 5 10-5", "M2 12l10 5 10-5"]),
}


def svg_content(name: str, paths: list[str]) -> str:
    paths_xml = "\n".join(
        f'  <path d="{p}"/>' for p in paths
    )
    title = name.replace("_", " ").title()
    return f'''<?xml version="1.0" encoding="UTF-8"?>
<svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" role="img" aria-label="{title}">
{paths_xml}
</svg>
'''


def android_path(path_d: str) -> str:
    """Convert SVG path d to Android vector pathData (spaces to commas in coords)."""
    # Android accepts same path syntax mostly; normalize spaces
    return re.sub(r"(\d)-", r"\1,-", path_d.replace(" ", ",").replace(",,", ","))


def vector_drawable(name: str, paths: list[str]) -> str:
    path_elements = []
    for p in paths:
        pd = p.replace(" ", ",")
        pd = re.sub(r"(\d)-", r"\1,-", pd)
        path_elements.append(
            f'    <path\n        android:pathData="{pd}"\n'
            f'        android:strokeWidth="2"\n'
            f'        android:strokeColor="#FF000000"\n'
            f'        android:fillColor="@android:color/transparent"\n'
            f'        android:strokeLineCap="round"\n'
            f'        android:strokeLineJoin="round"/>'
        )
    body = "\n".join(path_elements)
    res_name = f"cc_ic_{name}"
    return f'''<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
{body}
</vector>
'''


def main() -> None:
    assert len(ICONS) >= 100, f"Expected 100+ icons, got {len(ICONS)}"
    categories: dict[str, list[str]] = {}

    for name, (category, paths) in sorted(ICONS.items()):
        categories.setdefault(category, []).append(name)
        cat_dir = SVG_DIR / category
        cat_dir.mkdir(parents=True, exist_ok=True)
        (cat_dir / f"{name}.svg").write_text(svg_content(name, paths), encoding="utf-8")
        DRAWABLE_DIR.mkdir(parents=True, exist_ok=True)
        (DRAWABLE_DIR / f"cc_ic_{name}.xml").write_text(vector_drawable(name, paths), encoding="utf-8")

    # Kotlin index
    entries = []
    for name, (category, _) in sorted(ICONS.items()):
        entries.append(
            f'        SvgIcon("{name}", "{category}", "cc_ic_{name}", R.drawable.cc_ic_{name}),'
        )
    index_kt = f'''package com.composecraft

import com.composecraft.ui.R

/** Index of {len(ICONS)} precise SVG icons — search IDE: ComposeCraftSvgIndex */
object ComposeCraftSvgIndex {{
    const val SVG_COUNT = {len(ICONS)}

    data class SvgIcon(
        val id: String,
        val category: String,
        val drawableName: String,
        val drawableRes: Int,
    )

    val icons: List<SvgIcon> = listOf(
{chr(10).join(entries)}
    )

    val categories: List<String> = icons.map {{ it.category }}.distinct().sorted()

    fun byCategory(category: String): List<SvgIcon> = icons.filter {{ it.category == category }}

    fun find(id: String): SvgIcon? = icons.find {{ it.id == id }}
}}
'''
    INDEX_KT.write_text(index_kt, encoding="utf-8")

    # Catalog data
    cat_entries = []
    for name, (category, _) in sorted(ICONS.items()):
        label = name.replace("_", " ").title()
        cat_entries.append(
            f'        s("{name}", "{category}", "{label}", "cc_ic_{name}.svg"),'
        )
    catalog_kt = f'''package com.composecraft.catalog.data

object SvgCatalog {{
    val category = ComponentCategory(
        id = "svg_icons",
        title = "SVG Icons",
        description = "{len(ICONS)} precise 24×24 stroke icons as SVG + vector drawable",
        emoji = "🎨",
    )

    data class SvgAsset(
        val id: String,
        val categoryId: String,
        val name: String,
        val svgPath: String,
    )

    val assets: List<SvgAsset> = listOf(
{chr(10).join(cat_entries)}
    )

    private fun s(id: String, cat: String, name: String, file: String) = SvgAsset(
        id = id,
        categoryId = cat,
        name = name,
        svgPath = "composecraft/src/main/assets/svg/$cat/$file",
    )
}}
'''
    CATALOG_KT.write_text(catalog_kt, encoding="utf-8")

    print(f"Generated {len(ICONS)} SVG icons in {len(categories)} categories")
    for cat, names in sorted(categories.items()):
        print(f"  {cat}: {len(names)}")


if __name__ == "__main__":
    main()
