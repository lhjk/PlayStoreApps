#!/bin/bash
# Export SVG assets to PNG for Google Play Store
# Requires: sudo apt-get install librsvg2-bin

set -e

echo "Exporting Tip Calculator Pro store assets..."

# Create output directory
mkdir -p exported

# App Icon (512 x 512)
echo "Exporting app icon (512x512)..."
rsvg-convert -w 512 -h 512 icon.svg -o exported/icon-512x512.png

# Feature Graphic (1024 x 500)
echo "Exporting feature graphic (1024x500)..."
rsvg-convert -w 1024 -h 500 feature-graphic.svg -o exported/feature-graphic-1024x500.png

# Screenshots (1080 x 1920 - phone portrait)
echo "Exporting screenshots (1080x1920)..."
rsvg-convert -w 1080 -h 1920 screenshot-01-calculator.svg -o exported/screenshot-01-calculator.png
rsvg-convert -w 1080 -h 1920 screenshot-02-split.svg -o exported/screenshot-02-split.png
rsvg-convert -w 1080 -h 1920 screenshot-03-history.svg -o exported/screenshot-03-history.png
rsvg-convert -w 1080 -h 1920 screenshot-04-settings.svg -o exported/screenshot-04-settings.png

echo ""
echo "✅ Export complete!"
echo ""
echo "Files ready for upload:"
ls -la exported/
