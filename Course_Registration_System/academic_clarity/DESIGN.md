---
name: Academic Clarity
colors:
  surface: '#f8f9ff'
  surface-dim: '#ccdbf3'
  surface-bright: '#f8f9ff'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#eff4ff'
  surface-container: '#e6eeff'
  surface-container-high: '#dce9ff'
  surface-container-highest: '#d5e3fc'
  on-surface: '#0d1c2e'
  on-surface-variant: '#444651'
  inverse-surface: '#233144'
  inverse-on-surface: '#eaf1ff'
  outline: '#757682'
  outline-variant: '#c5c5d3'
  surface-tint: '#4059aa'
  primary: '#00236f'
  on-primary: '#ffffff'
  primary-container: '#1e3a8a'
  on-primary-container: '#90a8ff'
  inverse-primary: '#b6c4ff'
  secondary: '#006c4a'
  on-secondary: '#ffffff'
  secondary-container: '#82f5c1'
  on-secondary-container: '#00714e'
  tertiary: '#272b2d'
  on-tertiary: '#ffffff'
  tertiary-container: '#3d4143'
  on-tertiary-container: '#aaadaf'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#dce1ff'
  primary-fixed-dim: '#b6c4ff'
  on-primary-fixed: '#00164e'
  on-primary-fixed-variant: '#264191'
  secondary-fixed: '#85f8c4'
  secondary-fixed-dim: '#68dba9'
  on-secondary-fixed: '#002114'
  on-secondary-fixed-variant: '#005137'
  tertiary-fixed: '#e0e3e5'
  tertiary-fixed-dim: '#c4c7c9'
  on-tertiary-fixed: '#191c1e'
  on-tertiary-fixed-variant: '#444749'
  background: '#f8f9ff'
  on-background: '#0d1c2e'
  surface-variant: '#d5e3fc'
typography:
  display-lg:
    fontFamily: Inter
    fontSize: 48px
    fontWeight: '700'
    lineHeight: 56px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Inter
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
    letterSpacing: -0.01em
  headline-lg-mobile:
    fontFamily: Inter
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
  headline-md:
    fontFamily: Inter
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
  body-lg:
    fontFamily: Inter
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-md:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.01em
  label-sm:
    fontFamily: Inter
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 4px
  xs: 8px
  sm: 16px
  md: 24px
  lg: 40px
  xl: 64px
  gutter: 24px
  margin-mobile: 16px
  margin-desktop: 48px
---

## Brand & Style

The brand personality is authoritative yet accessible, designed to foster a focused and trustworthy learning environment. The target audience includes students, educators, and administrators who require a platform that prioritizes information density without sacrificing legibility. 

The design system adopts a **Corporate / Modern** style with a leaning toward **Minimalism**. It utilizes a systematic approach to hierarchy, heavy use of whitespace to reduce cognitive load, and a refined professional aesthetic. The emotional response should be one of calm, competence, and intellectual rigor. Visual clutter is intentionally eliminated to ensure the user’s primary focus remains on the educational content.

## Colors

The palette is anchored by a deep Navy Blue, selected to evoke stability and institutional trust. Emerald Green is reserved strictly for success states, progress indicators, and completion actions to provide a positive psychological reinforcement for learners. 

A sophisticated range of Slate Grays handles the typographic hierarchy and UI borders, ensuring high contrast while avoiding the harshness of pure black. The background strategy utilizes a very light Slate tint to differentiate the canvas from white content cards.

- **Primary (Navy):** Brand presence, primary actions, and active navigation states.
- **Secondary (Emerald):** Success messages, "Mark as Complete," and positive progress bars.
- **Neutral (Slate):** Body text, captions, and structural dividers.
- **Surface:** Pure white (#ffffff) for content areas, with a light gray (#f8fafc) for the global background.

## Typography

This design system uses **Inter** exclusively to maintain a functional and systematic appearance. The typographic scale is optimized for long-form reading and structured data.

- **Headlines:** Use Bold (700) or SemiBold (600) weights with slight negative letter spacing to maintain a compact, authoritative feel.
- **Body:** Standardized at 16px for optimal legibility across devices. Line heights are kept generous (1.5x) to prevent eye strain during long study sessions.
- **Labels:** Used for navigation items, tags, and small UI metadata, often utilizing a slightly heavier weight to distinguish from body copy at smaller sizes.

## Layout & Spacing

The design system employs a **Fluid Grid** model based on an 8pt spacing system to ensure mathematical harmony between elements.

- **Desktop:** 12-column grid with 24px gutters and 48px outer margins. Content-heavy pages (like lessons) should use a constrained central column (max-width: 800px) to maintain readable line lengths.
- **Tablet:** 8-column grid with 24px gutters and 32px outer margins.
- **Mobile:** 4-column grid with 16px gutters and 16px outer margins.

Spacing should be used "generously" to separate distinct learning modules, creating a clear visual break between different types of information (e.g., video player vs. transcript).

## Elevation & Depth

Hierarchy is established through **Tonal Layers** and **Ambient Shadows**. The design avoids heavy gradients, relying instead on subtle elevation to indicate interactivity.

- **Level 0 (Background):** #f8fafc. The lowest layer.
- **Level 1 (Cards/Surface):** Pure white with a 1px border in #e2e8f0. No shadow. Used for secondary content.
- **Level 2 (Interactive):** Pure white with a 1px border and a subtle, soft shadow (0px 4px 6px -1px rgba(0, 0, 0, 0.05)). Used for primary lesson cards and hover states.
- **Level 3 (Floating):** Used for dropdowns and modals, featuring a more pronounced shadow to indicate temporary overlay (0px 10px 15px -3px rgba(0, 0, 0, 0.1)).

## Shapes

The shape language is consistent and approachable, using a standard **8px (0.5rem)** radius for most UI components. This "Rounded" setting balances the professional nature of the navy blue with a modern, friendly feel.

- **Standard (8px):** Buttons, Input fields, Cards, and Modals.
- **Large (16px):** Featured hero sections or large "Course Collections."
- **Full (Pill):** Used exclusively for Status Badges (e.g., "In Progress") and Search Bars to differentiate them from actionable buttons.

## Components

- **Buttons:** Primary buttons use the Navy Blue background with White text. Success actions (Complete Lesson) use Emerald Green. Secondary buttons use a Slate 1px outline. All buttons have an 8px corner radius and Medium font weight.
- **Input Fields:** Use a 1px Slate-200 border that thickens and changes to Navy Blue on focus. Labels sit clearly above the input in Label-MD styling.
- **Cards:** White background, 8px radius, and a 1px light border. For course cards, the image should be top-aligned with the same 8px radius on top corners.
- **Progress Bars:** A thin track in Slate-100 with a Primary Navy or Emerald Green fill.
- **Lists:** Clean, unbordered lists for transcripts; bordered list items for course curricula to provide clear touch targets.
- **Chips/Badges:** Small, pill-shaped elements with light tinted backgrounds (e.g., light green background with dark green text for "New" or "Completed").
- **Learning Module Header:** A persistent top-bar with breadcrumbs and a prominent "Next Lesson" primary button to guide the user's flow.