#!/bin/bash
set -e

claude --permission-mode acceptEdits -p "@CLAUDE.md @PRD.md @progress.txt \
1. Find the highest-priority incomplete task and work only on that task. \
   Use your judgment on priority - not necessarily the first in the list. \
2. Implement the task and write tests if the code has logic. \
3. Verify: ./mvnw compile -q && ./mvnw test -q \
4. Mark the task complete in PRD.md (change [ ] to [x]). \
5. Append your progress to progress.txt with what you completed and any notes for the next iteration. \
6. Make a git commit with a descriptive message. \
ONLY WORK ON A SINGLE TASK. \
If the PRD is complete, output <promise>COMPLETE</promise>."