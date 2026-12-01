---
layout: intro
class: section-intro
---

# Build speed

## Compiler and Native builds

---
class: diagram-slide
---

# Faster builds

<CardGrid :columns="3" :scale="1.45" :cards="[
  { title: '40% faster', body: 'linkRelease tasks, 2.3.0', icon: 'flash' },
  { title: '-13 GB', body: 'peak memory of one release link, 2.4.0', icon: 'meter' },
  { title: 'Incremental klibs', body: 'kotlin.incremental.native, Beta in 2.4.20', icon: 'layers' },
  { title: 'Type inference', body: 'fewer constraints on complex generics, 2.5.0', icon: 'tree' },
  { title: 'Native image', body: 'kotlinc with faster startup, Experimental in 2.4.20', icon: 'terminal' },
  { title: 'Common code', body: 'new KMP compilation scheme, Experimental in 2.5.0', icon: 'renew' },
]" />

---
class: diagram-slide
---

# Roadmap: build speed

<div class="dg roadmap-group"><span class="dg-label">Kotlin/Native</span></div>

<CardGrid :columns="3" :scale="1.4" :cards="[
  { title: 'Release caches', body: 'Native compiler caches for release builds', icon: 'time', tag: 'new' },
  { title: 'Parallel Native tasks', body: 'without enabling the configuration cache', icon: 'flow', tag: 'new' },
  { title: 'Incremental klibs', body: 'on by default', icon: 'layers' },
]" />

<div class="dg roadmap-group"><span class="dg-label">Compiler and build tools</span></div>

<CardGrid :columns="3" :center="true" :scale="1.4" :cards="[
  { title: 'Incremental commonMain', body: 'K2 compiles only what changed in common code', icon: 'renew' },
  { title: 'Build Tools API', body: 'one compiler API for every build tool', icon: 'tool' },
]" />
