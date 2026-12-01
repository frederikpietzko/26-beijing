---
layout: intro
class: section-intro
---

# Tooling for agents

## The IDE as a tool

---
class: diagram-slide
---

# Three ways in

<CardGrid :columns="3" :scale="1.5" :cards="[
  { title: 'MCP server', body: 'tools of a running IntelliJ IDEA: problems, symbols, rename, run configurations', icon: 'application', tag: '2025.2+' },
  { title: 'Kotlin LSP', body: 'headless, for VS Code and terminal agents; KMP projects import since November', icon: 'code', tag: 'Alpha' },
  { title: 'IDE CLI', body: 'IntelliJ code insight as shell commands, no IDE window', icon: 'terminal', tag: 'new', variant: 'accent' },
]" />

---
class: diagram-slide
---

# IDE CLI

<FlowSteps :scale="1.5" :steps="[
  { title: 'Coding agent', sub: 'Claude Code, Codex, Junie', icon: 'bot' },
  { title: 'IDE CLI', sub: 'IntelliJ code insight from the terminal', icon: 'terminal', variant: 'accent' },
  { title: 'IntelliJ engine', sub: 'K2 analysis, Gradle project model', icon: 'cube' },
]" :arrows="['shell', 'headless']" />

<div class="dg scope">
  <span class="dg-label">works with</span>
  <span class="dg-chip green">JVM + Gradle</span>
</div>

---
class: code-slide
---

# Hot Reload MCP

```json
{
  "mcpServers": {
    "compose-hot-reload": {
      "command": "./gradlew",
      "args": ["--no-daemon", "--quiet", "--console=plain", "hotMcpServer"]
    }
  }
}
```

<div class="dg dg-chips tools">
  <span class="dg-chip code">reload</span>
  <span class="dg-chip code">take_screenshot</span>
  <span class="dg-chip code">get_semantic_tree</span>
  <span class="dg-chip code">get_logs</span>
  <span class="dg-chip code">click</span>
  <span class="dg-chip code">type_text</span>
  <span class="dg-chip code">scroll</span>
</div>

---
class: code-slide code-large
---

# Previews for agents

```bash
android preview list :app

android preview render :app \
    --fqn=com.example.feed.FeedCardKt.FeedCardPreview \
    --component-tree -o build/previews
```

---
class: code-slide
---

# Docs and skills

```bash
claude mcp add --transport http kotlinlang https://mcp.kotlinlang.org/mcp

npx skills add Kotlin/kotlin-agent-skills
```
