# What's new in Kotlin - Beijing 2026

Slidev deck using `slidev-theme-kotlin`, same theme and components as the Japan 2026 deck
(`frederikpietzko/26-japan-whats-new-in-kotlin`), with the focus moved to mobile: Kotlin Multiplatform,
Swift export, Compose Multiplatform and agentic tooling.

- `pnpm install`, then `pnpm dev`, then visit <http://localhost:3030>
- `pnpm build` builds the static site into `dist/`, `pnpm export` writes a PDF

Slide conventions live in [AGENTS.md](./AGENTS.md); the agent skills are in `.agents/skills/`
(`.claude/skills` is a symlink to it).

Deployed to GitHub Pages on every push to `main` (`.github/workflows/deploy.yaml`):
<https://frederikpietzko.github.io/26-beijing/>. The QR code on the Q&A slide
(`public/assets/qrcode.svg`) points there.
