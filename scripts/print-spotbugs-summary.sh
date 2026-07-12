#!/usr/bin/env sh
set -eu

REPORT="target/spotbugsXml.xml"

if [ ! -f "$REPORT" ]; then
    echo "No SpotBugs XML report found at $REPORT"
    echo "Run: ./mvnw -Dspotbugs.failOnError=false compile spotbugs:spotbugs"
    exit 1
fi

echo "SpotBugs findings in $REPORT:"
grep -o "<BugInstance[^>]*type='[^']*'" "$REPORT" | sed "s/.*type='//;s/'$//" | sort | uniq -c
