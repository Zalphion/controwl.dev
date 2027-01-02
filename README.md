# controwl.dev

Public Brochure Site: https://www.controwl.dev

This repository is made available for educational purposes only.
No public collaboration is intended.

## About

This site is a Static Site Generator (SSG), built with Gradle and kotlinx.html.
Elements of the underlying Landia template have been partially extracted into
components, and used to construct the site.

Interactivity has been replaced with Alpine.js; eliminating bootstrap js and most of the custom js.
Any hardcoded dependencies have been pruned and replaced with Gradle webjars.
These are injected by Gradle into the distribution package at build time.

## TODO

### Important

- contact us form (replaces email in terms and nicer to include)
- product screenshots in capabilities section
- share-mark
  - Export a 1200x630 PNG or JPEG with the Controwl name, the owl and a short product line. Point
    og:image at it on all pages, add og:image:width, og:image:height and og:image:alt, and add
    twitter:card="summary_large_image".

### Pre-Launch

- Showcase Video
- update product screenshots
- Switch to Paddle Production Endpoint
- Finish remaining launch SDKs

## Post-Launch

- replace remainder of document js with alpine
- Compile bootstrap with custom theme (eliminate remainder of landia styles)


## Licence

The source code in this repository is licensed under the Apache 2.0 Licence.
You can obtain a copy of the licence at https://www.apache.org/licenses/LICENSE-2.0.

### Exclusions: Branding and Trademark

The following exclusions apply:

- Product and company names
- Logos and graphical brand assets
- Trademarks, service marks, and associated branding
  The Apache 2.0 Licence does not grant permission to use these trademarks or
  branding assets in a way that suggests affiliation, sponsorship,
  endorsement, or that a modified version is an official product.

You may refer to the product by name when accurately describing
compatibility, interoperability, or the origin of the original
software.

Forks and derivative works must not imply that they are official
versions or endorsed by Zalphion Systems Inc.

### Exclusions: Styles Template

The remaining portions of the original "Landia" styles remain the property of BootstrapMade.com,
used under commercial licence.