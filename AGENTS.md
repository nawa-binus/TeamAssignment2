# Agent Instructions

## AI usage logging (required)

Every AI agent working in this repository (Claude Code, Codex, Copilot, Cursor, Gemini, etc.) must record its usage in `AIUSAGE.md` at the repository root.

For **every prompt** you receive from the user, append a new entry to the end of `AIUSAGE.md` before finishing your response. Never edit or delete existing entries.

Each entry must contain:

1. **Date** — the current date, in `YYYY-MM-DD` format.
2. **Tool** — the agent or application used (e.g. Claude Code, GitHub Copilot, ChatGPT).
3. **Model** — the exact model name and ID you are running as (e.g. `Claude Opus 5.5 (claude-opus-5-5)`). Do not guess; use the model identity given to you in your system/environment information.
4. **Prompt** — the user's prompt, copied verbatim. Do not summarize or paraphrase it. If it spans multiple lines, keep it inside the quote block.
5. **Summary of output** — one or two sentences on what you did or produced (files created/changed, answers given).

Use exactly this format:

```markdown
## YYYY-MM-DD — <Tool>

- **Model:** <model name> (`<model-id>`)
- **Prompt:**
  > <verbatim user prompt>
- **Output:** <short summary of what was done>
```

Separate entries with a blank line. If `AIUSAGE.md` does not exist, create it with the heading `# AI Usage Log` first.
