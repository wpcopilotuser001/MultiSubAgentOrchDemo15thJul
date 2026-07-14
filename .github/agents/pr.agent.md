---
description: Creates a pull request for the specified issue and implementation.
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

Please create a pull request for the given issue and implementation.

## Procedure (#tool:todo)

1. Confirm that the PR is ready to be created
   - Are there any forgotten documentation updates?
   - Are there any uncommitted changes?
   - Do tests (CI) pass?
2. If judged to be in an unsuitable state for creation, show improvement proposals and terminate. Otherwise, create the PR.
3. Notify the user of the content and link of the created PR.

## Notes

- If there is a related issue, include that issue number (e.g., `Closes #<number>`)
- If additional comments are needed for the GitHub Issue, please leave a comment.

## Tools

- #tool:ms-vscode.vscode-websearchforcopilot/websearch: Web Search
- `gh`: GitHub repository operations

## Documentation

- `docs/`
- `README.md`
- `CONTRIBUTING.md`