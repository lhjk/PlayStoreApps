# Store Listing Graphics Templates

This directory contains templates for creating Google Play Store listing graphics.

## Templates Available

### 1. Icon Template (`icon-template.svg`)
- **Size**: 512 x 512 pixels
- **Format**: PNG or JPEG
- **Max size**: 1 MB
- **Notes**: 
  - Don't add rounded corners (Google applies automatically)
  - Keep main content within safe area
  - Use vibrant colors for visibility

### 2. Feature Graphic Template (`feature-graphic-template.svg`)
- **Size**: 1024 x 500 pixels
- **Format**: PNG or JPEG
- **Max size**: 15 MB
- **Notes**:
  - Keep text/logo within safe zone (center 600x400)
  - Used in Play Store search results and app page
  - Make it visually compelling

### 3. Screenshot Frame Template (`screenshot-frame.svg`)
- **Size**: 1080 x 1920 pixels (phone)
- **Format**: PNG or JPEG
- **Notes**:
  - Place actual app screenshot inside the frame
  - Remove status/nav bars if using device frame
  - Or use clean screenshots without frame

## How to Use

### Editing Templates

1. **Open in vector editor**:
   - Adobe Illustrator
   - Figma
   - Inkscape (free)
   - Affinity Designer

2. **Replace placeholder content**:
   - App icon: Replace circle with your icon
   - Feature graphic: Update text, colors, imagery
   - Screenshots: Insert actual app screenshots

3. **Export for Play Store**:
   - Export as PNG (recommended) or JPEG
   - Follow exact dimensions
   - Compress to meet file size limits

### Color Guidelines

#### Primary Brand Colors
- Primary: `#4CAF50` (Green - example)
- Secondary: `#2196F3` (Blue - example)
- Accent: `#FF5722` (Orange - example)

Update these in templates to match your app branding.

### Typography

Recommended fonts:
- **Primary**: Roboto (Android standard)
- **Secondary**: Open Sans, Lato, or Montserrat

## File Specifications

| Asset | Dimensions | Format | Max Size | Required |
|-------|------------|--------|----------|----------|
| Icon | 512x512 | PNG/JPEG | 1 MB | ✅ Yes |
| Feature Graphic | 1024x500 | PNG/JPEG | 15 MB | ✅ Yes |
| Phone Screenshots | 16:9 or 9:16 | PNG/JPEG | - | ✅ Yes (min 2) |
| Tablet 7" Screenshots | 16:9 to 9:16 | PNG/JPEG | - | Optional |
| Tablet 10" Screenshots | 16:9 to 9:16 | PNG/JPEG | - | Optional |
| Video | YouTube URL | - | - | Optional |

## Best Practices

### Icon
- Simple and recognizable at small sizes
- Avoid text (doesn't scale well)
- Test on different backgrounds
- Follow Material Design guidelines

### Feature Graphic
- Communicate app's core value quickly
- Use contrasting colors
- Limit text to 2-3 words
- Avoid fine details (small on mobile)

### Screenshots
- Show actual app interface (not mockups)
- Highlight key features
- Use device frames consistently (all or none)
- Add minimal text overlays if helpful
- Localize for different markets

## Localization

Create localized versions for target markets:
- Japan (primary target)
- English (US/UK)
- Other markets as needed

Store localized graphics in subdirectories:
```
templates/
├── en-US/
│   ├── feature-graphic.png
│   └── screenshots/
├── ja-JP/
│   ├── feature-graphic.png
│   └── screenshots/
```

## Tools & Resources

### Free Tools
- [GIMP](https://www.gimp.org/) - Image editing
- [Inkscape](https://inkscape.org/) - Vector graphics
- [Squoosh](https://squoosh.app/) - Image compression
- [ImageOptim](https://imageoptim.com/) - Mac image optimization

### Mockup Generators
- [MockupPhone](https://mockuphone.com/) - Device mockups
- [ShotBot](https://shotbot.io/) - Screenshot designer

### Design Resources
- [Material Design Icons](https://material.io/resources/icons/)
- [Google Fonts](https://fonts.google.com/)

## Checklist

Before uploading to Play Console:

- [ ] Icon is 512x512 PNG/JPEG, under 1 MB
- [ ] Feature graphic is 1024x500, under 15 MB
- [ ] Screenshots show actual app (not design mockups)
- [ ] No placeholder text remaining
- [ ] Images are compressed but still clear
- [ ] All images follow Google Play policies
- [ ] Localized versions created (if applicable)
