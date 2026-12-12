# engine-cap4k-addon

This module contributes `only-engine-enum-translation` to Keel. It generates
adapter-module components that translate Keel shared and aggregate-local enums
using only-engine runtime types. The module uses
`io.github.ldmoxeii:keel-generator-api` as a compile-only SPI dependency; Keel
provides the SPI at runtime.

Add the extension as a `keelPipeline` dependency in a Gradle consumer, or
pass its JAR to the Keel CLI with `--plugin`. The provider ID remains
`only-engine`.

Bean Validation annotation generation is built into Keel. It does not require
this extension or an only-engine runtime dependency.

## Same-cycle verification

When the required Keel version is not yet published, build this repository
against a local Keel checkout:

```powershell
.\gradlew.bat "-PonlyEngine.cap4kCompositePath=C:/path/to/cap4k" build
```
