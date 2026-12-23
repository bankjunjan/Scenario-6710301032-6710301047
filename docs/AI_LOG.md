# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-09 | winxtxrgit and bankjunjan | none (instructor sample draft); Claude Code for the 4 contract tests and the method body | findByRating draft and 2 tests; 4 tests and the fixed method body | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected the draft body and its null test; kept 1 draft test and the @see idea |
| 2026-12-23 | winxtxrgit | Claude Code (Claude Sonnet 5.5) kit draft; Claude Code (Claude Opus 5.6) for the rest | kit draft: newForm and create; Opus 5.6: show, ratings, 404, search, sort, page style, 26 demo movies and their tests (extras allowed by the instructor) | ./mvnw -B verify green, 73 tests; not reviewed by the pair yet | kept newForm and create of the kit draft; replaced its index |
| 2026-12-23 | winxtxrgit | Claude Code (Claude Opus 5.6) | L5 task 8: pasted MovieApiController, its test and ApiExceptionHandler from the kit, filled blanks 8.2, 8.3 and 8.5 from the instructor slides; removed the duplicate 404 handler in MoviesController | API test red before the handler, green after; ./mvnw -B verify green, 75 tests; curl and Swagger UI on the running app; not reviewed by the pair yet | kept the kit code as given |
