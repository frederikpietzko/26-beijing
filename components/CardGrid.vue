<!--
  A grid of short statement cards: the replacement for a bullet list when a
  slide has to show several parallel things (reviewer focuses, tool families).
  Each card is an icon, a short title and at most one line of text.

  cards:   [{ title, body?, icon?, tag?, variant? }]
           variant: accent | green | danger | plain | ghost
  columns: number of columns (default 3)
  center:  centre a short last row; cards keep the width they would have in a
           full row of `columns` (flex instead of grid)
-->
<script setup lang="ts">
interface Card {
  title: string
  body?: string
  icon?: string
  tag?: string
  variant?: string
}

withDefaults(defineProps<{ cards: Card[], columns?: number, scale?: number, center?: boolean }>(), { columns: 3, scale: 1.3, center: false })
</script>

<template>
  <div
    class="dg card-grid"
    :class="{ centered: center }"
    :style="center ? { '--columns': columns, zoom: scale } : { gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))`, zoom: scale }"
  >
    <section v-for="card in cards" :key="card.title" class="dg-box" :class="card.variant">
      <header class="dg-head">
        <DgIcon v-if="card.icon" :name="card.icon" />
        <span>{{ card.title }}</span>
        <span v-if="card.tag" class="dg-chip card-tag">{{ card.tag }}</span>
      </header>
      <div v-if="card.body" class="dg-sub">{{ card.body }}</div>
    </section>
  </div>
</template>

<style scoped>
.card-grid {
  display: grid;
  gap: 1.1rem;
  margin-top: 1.8rem;
}

/* A short row centred under a full one: same card width, flex instead of grid. */
.card-grid.centered {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
}

.card-grid.centered > .dg-box {
  flex: 0 0 calc((100% - (var(--columns) - 1) * 1.1rem) / var(--columns));
}

.card-grid .dg-box {
  min-height: 7.5rem;
  padding: 1.1rem 1.2rem;
  gap: 0.6rem;
}

.card-grid .dg-head { font-size: 1.35rem; }
.card-grid .dg-sub { font-size: 1.05rem; }

.card-tag {
  margin-left: auto;
  padding: 0.25rem 0.55rem;
  font-size: 0.75rem;
}
</style>
