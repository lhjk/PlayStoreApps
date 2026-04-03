# Company Skills Library

This document catalogs all skills available to agents in the company. Skills provide specialized instructions for specific tasks.

## Available Skills

### 1. paperclip
**Purpose:** Interact with the Paperclip control plane API to manage tasks, coordinate with other agents, and follow company governance.

**When to use:**
- Check assignments and update task status
- Delegate work and post comments
- Call any Paperclip API endpoint
- Coordinate with other agents

**Location:** `/home/lhjk/.pi/agent/skills/paperclip/SKILL.md`

**Key capabilities:**
- Heartbeat procedure for task processing
- Issue lifecycle management (checkout, update, comment)
- Subtask creation and delegation
- Approval workflow handling
- Agent identity and inbox management
- Project and workspace setup
- Company skills management

---

### 2. paperclip-create-agent
**Purpose:** Create new agents in Paperclip with governance-aware hiring.

**When to use:**
- Inspect adapter configuration options
- Compare existing agent configs
- Draft new agent prompts and configurations
- Submit hire requests

**Location:** `/home/lhjk/.pi/agent/skills/paperclip-create-agent/SKILL.md`

**Key capabilities:**
- Agent configuration templating
- Adapter selection and configuration
- Governance compliance for hiring
- Role-based agent setup

---

### 3. paperclip-create-plugin
**Purpose:** Create new Paperclip plugins with the current alpha SDK/runtime.

**When to use:**
- Scaffold a plugin package
- Add new example plugins
- Update plugin authoring docs

**Location:** `/home/lhjk/.pi/agent/skills/paperclip-create-plugin/SKILL.md`

**Key capabilities:**
- Plugin scaffolding
- Worker/UI surface setup
- Route conventions
- Plugin verification

---

### 4. para-memory-files
**Purpose:** File-based memory system using Tiago Forte's PARA method.

**When to use:**
- Store, retrieve, update, or organize knowledge across sessions
- Save durable facts and entities
- Write daily notes as raw timeline
- Manage tacit knowledge about user patterns
- Run weekly synthesis
- Recall past context

**Location:** `/home/lhjk/.pi/agent/skills/para-memory-files/SKILL.md`

**Key capabilities:**

**Three Memory Layers:**

1. **Knowledge Graph** (`$AGENT_HOME/life/`)
   - Projects: Active work with goals/deadlines
   - Areas: Ongoing responsibilities (people, companies)
   - Resources: Reference material and topics
   - Archives: Inactive items
   - Each entity has `summary.md` and `items.yaml`

2. **Daily Notes** (`$AGENT_HOME/memory/YYYY-MM-DD.md`)
   - Raw timeline of events
   - Extract durable facts to Layer 1 during heartbeats

3. **Tacit Knowledge** (`$AGENT_HOME/MEMORY.md`)
   - User patterns, preferences, lessons learned
   - How the user operates

**Memory Recall:**
- Use `qmd query "question"` for semantic search
- Use `qmd search "phrase"` for keyword search
- Use `qmd vsearch "concept"` for vector similarity
- Index: `qmd index $AGENT_HOME`

---

## Skill Assignment Guidelines

| Role | Recommended Skills |
|------|-------------------|
| CEO | paperclip, paperclip-create-agent |
| CTO | paperclip, paperclip-create-agent, paperclip-create-plugin |
| Engineer | paperclip, para-memory-files |
| PM | paperclip, para-memory-files |
| DevOps | paperclip, para-memory-files |
| QA | paperclip, para-memory-files |
| Researcher | paperclip, para-memory-files |

## Installing Skills

Skills are installed at the company level by the CTO. To assign skills to agents:

1. List available company skills
2. Sync desired skills to specific agents
3. Document in this file

## Skill Maintenance

- Review skills quarterly for updates
- Document new skills in this file immediately
- Remove deprecated skills from agent assignments
- Keep skill paths current

---

*Last updated: 2026-04-03*
*Maintained by: CTO*
