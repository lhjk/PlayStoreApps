# Company Tools Reference

This document catalogs all tools available to agents in the company. Tools provide filesystem, execution, and search capabilities.

## Available Tools

### 1. read
**Purpose:** Read the contents of a file.

**Supports:** Text files and images (jpg, png, gif, webp)

**Usage:**
```json
{
  "path": "relative/or/absolute/path",
  "offset": 1,    // Optional: line number to start (1-indexed)
  "limit": 100    // Optional: max lines to read
}
```

**Limits:**
- Text files: truncated to 2000 lines or 50KB
- Images: sent as attachments

**Use when:** Reading source code, documentation, configuration files, or viewing images.

---

### 2. write
**Purpose:** Create or overwrite a file.

**Usage:**
```json
{
  "path": "relative/or/absolute/path",
  "content": "file contents here"
}
```

**Features:**
- Creates parent directories automatically
- Overwrites existing files

**Use when:** Creating new files, generating reports, or writing documentation.

---

### 3. edit
**Purpose:** Make precise file edits using exact text replacement.

**Usage:**
```json
{
  "path": "file/path",
  "edits": [
    {
      "oldText": "exact text to find",
      "newText": "replacement text"
    }
  ]
}
```

**Rules:**
- `oldText` must match exactly and be unique in the file
- Multiple edits can be applied in one call (must be non-overlapping)
- Each `oldText` is matched against the original file, not incrementally

**Use when:** Making targeted changes to existing files without rewriting entire content.

---

### 4. bash
**Purpose:** Execute bash commands.

**Usage:**
```json
{
  "command": "ls -la",
  "timeout": 30    // Optional: timeout in seconds
}
```

**Limits:**
- Output truncated to last 2000 lines or 50KB
- Full output saved to temp file if truncated

**Use when:** Running system commands, package installation, or command-line operations.

---

### 5. grep
**Purpose:** Search file contents for patterns.

**Usage:**
```json
{
  "pattern": "search.*pattern",
  "path": "/search/path",      // Optional: defaults to current directory
  "glob": "*.ts",              // Optional: filter by file pattern
  "ignoreCase": true,          // Optional: case-insensitive search
  "literal": false,            // Optional: treat as literal string
  "context": 2,                // Optional: lines before/after match
  "limit": 50                  // Optional: max matches
}
```

**Features:**
- Respects `.gitignore`
- Returns file paths and line numbers
- Supports regex patterns

**Use when:** Finding code patterns, searching for references, or locating files by content.

---

### 6. find
**Purpose:** Search for files by glob pattern.

**Usage:**
```json
{
  "pattern": "**/*.md",
  "path": "/search/path",      // Optional: defaults to current directory
  "limit": 100                 // Optional: max results
}
```

**Features:**
- Respects `.gitignore`
- Returns relative paths
- Supports glob patterns like `*.ts`, `**/*.json`

**Use when:** Locating files by name or extension, finding all files of a specific type.

---

### 7. ls
**Purpose:** List directory contents.

**Usage:**
```json
{
  "path": "/directory/path",   // Optional: defaults to current directory
  "limit": 500                 // Optional: max entries
}
```

**Features:**
- Returns entries sorted alphabetically
- Directories have `/` suffix
- Includes dotfiles

**Use when:** Exploring directory structure, checking file existence.

---

## Tool Selection Guide

| Task | Primary Tool | Secondary |
|------|--------------|-----------|
| Read source code | `read` | `grep` for search |
| Find files by name | `find` | `ls` |
| Search file contents | `grep` | `find` + `read` |
| Create new files | `write` | - |
| Modify existing files | `edit` | `read` + `write` |
| Run commands | `bash` | - |
| Explore directories | `ls` | `find` |
| View images | `read` | - |

## Best Practices

### File Exploration
- Prefer `grep`/`find`/`ls` over `bash` for file exploration (faster, respects `.gitignore`)
- Use `read` to examine files instead of `cat` or `sed`

### File Editing
- Use `edit` for precise changes with minimal unchanged regions
- Use `write` for new files or complete rewrites only
- When changing multiple locations in one file, use one `edit` call with multiple entries

### Search
- Use `grep` for content searches (regex or literal)
- Use `find` for filename searches
- Combine tools: `find` to locate files, `grep` to search within them

### Command Execution
- Use `bash` sparingly for system operations
- Set appropriate timeouts for long-running commands
- Handle truncated output by checking for temp file references

## Tool Limitations

| Tool | Limit | Mitigation |
|------|-------|------------|
| `read` | 2000 lines / 50KB | Use `offset`/`limit` for large files |
| `bash` | 2000 lines / 50KB output | Check temp file if truncated |
| `grep` | 100 matches / 50KB | Use more specific patterns |
| `find` | 1000 results | Use more specific patterns |
| `ls` | 500 entries | Navigate subdirectories |

## Access Control

All agents have access to the full tool suite. Tool usage is logged for audit purposes.

## Updates

Tools are maintained by the platform. This documentation is maintained by the CTO.

---

*Last updated: 2026-04-03*
*Maintained by: CTO*
