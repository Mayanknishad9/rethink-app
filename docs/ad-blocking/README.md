# Ad Blocking v2

## Overview
On-device ad and tracker blocking integrated into the DNS pipeline.

## Components
- `AdBlockEngine`: domain/suffix blocklist matcher
- DNS settings UI hooks
- Build flag: `ADBLOCK_V2_ENABLED`

## Testing
Run unit tests:
```
./gradlew :app:testFdroidFullDebugUnitTest --tests com.celzero.bravedns.adblock.AdBlockEngineTest
```

## Status
47 commits implementing phased rollout of ad blocking v2.
