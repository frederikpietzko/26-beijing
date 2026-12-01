# AGENTS.md

Slidev deck for "What's new in Kotlin" (Beijing, 2026), `theme: kotlin`. The audience builds large
Android and iOS apps, so the deck leans on Kotlin Multiplatform, Swift export, Compose Multiplatform and
agentic tooling. Don't name the customer on the slides.

This repo is public. No speaker notes in the deck, nothing internal or unannounced, and roadmap slides
name no future versions or dates (use "Next", "Later", "Planned"). Only publicly available information.

- Read the `slidev` and `slidev-theme-kotlin` skills before touching slide syntax, and the
  `talk-slides` skill for how the author wants slides to look and read (one idea per slide, short titles,
  no bullets on screen, 1 slide per minute).
- Skills live in `.agents/skills/`; `.claude/skills` is a symlink to it.
- Layout: `slides.md` (headmatter, cover, agenda, `src:` includes), `pages/NN-topic.md` (one per agenda
  section), `components/` (Vue diagrams), `styles.css` (+ `diagram.css`, `deck.css`),
  `setup/routes.ts` (keeps Slidev's presenter view on phones; see its comment).
- Compiler messages on slides are reproduced in `examples/` first (see `examples/README.md`).
- Run: `pnpm dev`. Build: `pnpm build`. PDF: `pnpm export`.
