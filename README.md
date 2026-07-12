# SpotBugs Static Bugs Demo

This is a small Java project for teaching SpotBugs. It intentionally contains static-analysis findings so students can run the tool, read the report, fix one issue, and rerun the check.

## What Is Set Up

- Java source is under `src/main/java`.
- The project uses Maven with the project-local `./mvnw` script, so a global Maven install is not required.
- SpotBugs is configured in `pom.xml` with `spotbugs-maven-plugin` `4.10.2.0` and SpotBugs core `4.10.2`.
- VS Code tasks are available for compile, report generation, and failing quality checks.

SpotBugs analyzes compiled bytecode, so every SpotBugs run first needs compiled classes. The Maven commands below handle that for you.

## First Run

Compile the project:

```sh
./mvnw compile
```

Generate a SpotBugs report without failing the tutorial build:

```sh
./mvnw -Dspotbugs.failOnError=false compile spotbugs:spotbugs
```

Open the HTML report:

```sh
open target/site/spotbugs.html
```

For a terminal summary:

```sh
./scripts/print-spotbugs-summary.sh
```

Run SpotBugs as a quality gate. This should fail because the project deliberately contains bugs:

```sh
./mvnw verify
```

## VS Code Usage

Open the Command Palette and run `Tasks: Run Task`, then choose one of:

- `Java: compile`
- `SpotBugs: generate report`
- `SpotBugs: check and fail build`

The report task writes:

- `target/site/spotbugs.html`
- `target/spotbugsXml.xml`
- `target/spotbugsSarif.json`

## SpotBugs Findings To Discuss

Look in `src/main/java/edu/tutorial/spotbugs/BuggyExamples.java`.

- `findBookTitle` dereferences `record` inside a branch where it is known to be `null`.
- `isCheckedOutBy` and `matchesGenre` compare strings with `==` instead of `.equals`.
- `logCheckout` opens a writer and never closes it.
- `getDueDate`, `setDueDate`, and `DEFAULT_GENRES` expose mutable internal state.
- `catalogTag` is assigned in the constructor but never read anywhere.
- `encodeTitle` converts a `String` to bytes using the platform default encoding instead of an explicit charset.

The current expected SpotBugs report has 9 findings across 9 categories:

```text
1 EI_EXPOSE_REP
1 EI_EXPOSE_REP2
2 ES_COMPARING_PARAMETER_STRING_WITH_EQ
1 MS_PKGPROTECT
1 NP_ALWAYS_NULL
1 NP_LOAD_OF_KNOWN_NULL_VALUE
1 OS_OPEN_STREAM
1 URF_UNREAD_FIELD
1 DM_DEFAULT_ENCODING
```

There is also one extra manual-review bug for discussion: `shelfIndex` uses `Math.abs`, which can still return a negative value for `Integer.MIN_VALUE`. SpotBugs 4.10.2 does not report that issue in this project, which is useful for teaching that static analysis is powerful but not complete.

## Useful Tutorial Flow

1. Run `./mvnw -Dspotbugs.failOnError=false compile spotbugs:spotbugs`.
2. Open `target/site/spotbugs.html`.
3. Pick one warning and inspect its line number and bug code.
4. Fix the code.
5. Rerun the report command.
6. Finish with `./mvnw verify` to show SpotBugs as a CI quality gate.

## References

- SpotBugs home: https://spotbugs.github.io/
- SpotBugs manual: https://spotbugs.readthedocs.io/en/stable/
- SpotBugs Maven plugin: https://spotbugs.github.io/spotbugs-maven-plugin/
- Bug pattern reference: https://spotbugs.readthedocs.io/en/stable/bugDescriptions.html
- Tutorial walkthrough: `TUTORIAL_WALKTHROUGH.md`
