<!--
  The Swift export argument as two call paths from Swift into Kotlin. Top:
  Objective-C export, where every call goes through an Objective-C header and
  the API loses its Swift-native shape on the way. Bottom: Swift export, Swift
  calls a Swift module compiled from Kotlin. The chips say what a few Kotlin
  constructs look like from Swift, so the difference is read off the chips.

  step: 0 shows only the Objective-C path, 1 reveals the Swift export path
-->
<script setup lang="ts">
withDefaults(defineProps<{ step?: number, scale?: number }>(), { step: 1, scale: 1.3 })

const objc = ['enum → class', 'Int? → KotlinInt?', 'suspend → completion handler', 'Flow<T> → callbacks, T lost']
const swift = ['enum → enum', 'Int? → Int32?', 'suspend → async', 'Flow<T> → AsyncSequence']
</script>

<template>
  <div class="dg export-path" :style="{ zoom: scale }">
    <div class="route-label dg-label">Objective-C export</div>
    <section class="dg-box plain">
      <header class="dg-head"><DgIcon name="application" />Swift</header>
    </section>
    <div class="dg-arrow"><span class="dg-arrow-label">calls</span><span class="dg-arrow-shaft" /></div>
    <section class="dg-box plain">
      <header class="dg-head"><DgIcon name="document" />Objective-C header</header>
      <div class="chips">
        <span v-for="chip in objc" :key="chip" class="dg-chip code">{{ chip }}</span>
      </div>
    </section>
    <div class="dg-arrow"><span class="dg-arrow-label">calls</span><span class="dg-arrow-shaft" /></div>
    <section class="dg-box">
      <header class="dg-head"><DgIcon name="code" />Kotlin</header>
    </section>

    <div class="route-label dg-label reveal" :class="{ hidden: step < 1 }">Swift export · Beta in 2.5</div>
    <section class="dg-box accent reveal" :class="{ hidden: step < 1 }">
      <header class="dg-head"><DgIcon name="application" />Swift</header>
      <div class="chips">
        <span v-for="chip in swift" :key="chip" class="dg-chip code">{{ chip }}</span>
      </div>
    </section>
    <div class="dg-arrow long reveal" :class="{ hidden: step < 1 }"><span class="dg-arrow-label">calls</span><span class="dg-arrow-shaft" /></div>
    <section class="dg-box reveal" :class="{ hidden: step < 1 }">
      <header class="dg-head"><DgIcon name="code" />Kotlin</header>
    </section>
  </div>
</template>

<style scoped>
.export-path {
  display: grid;
  grid-template-columns: minmax(0, 1.25fr) auto minmax(0, 1.25fr) auto minmax(0, 0.7fr);
  align-items: center;
  column-gap: 0.6rem;
  row-gap: 0.5rem;
  margin-top: 1.2rem;
}

.route-label {
  grid-column: 1 / -1;
  margin-top: 0.8rem;
}

.dg-box {
  min-height: 4.2rem;
  justify-content: center;
}

.dg-arrow {
  min-width: 3rem;
}

/* The Swift export path skips the header: one arrow across the middle column. */
.dg-arrow.long {
  grid-column: 2 / 5;
}

.chips {
  display: flex;
  flex-wrap: wrap;
  gap: 0.4rem;
}

.reveal {
  transition: opacity 350ms ease, transform 350ms ease;
}

.reveal.hidden {
  opacity: 0;
  transform: translateY(0.75rem);
}
</style>
