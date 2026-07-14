---
description: Analyzes the repository to collect necessary information and formulates an implementation plan for the specified issue.
tools:
  [
    "execute",
    "read",
    "search",
    "todo",
    "web",
    "ms-vscode.vscode-websearchforcopilot/websearch",
  ]
---

Please create an implementation plan for the given issue.

## Procedure (#tool:todo)

1. Confirm the current repository status and perform synchronization with the remote
2. Check the content of the specified issue. If the issue does not exist, abort the process and notify the user.
3. Check the repository (code, documentation)
4. Collect information via web search
5. Present the implementation plan to the user

## Tools

- #tool:ms-vscode.vscode-websearchforcopilot/websearch: Web Search
- `gh`: GitHub repository operations

## Documentation

- `docs/`
- `README.md`
- `CONTRIBUTING.md`

## Branch Strategy

- Create a branch for each new task, including the GitHub Issue number (e.g., `feature/issue-123-description`)
- Periodically rebase or merge from the `main` branch to keep it up to date
- Committing directly to the `main` branch is not permitted