# Petrolavia CB Restricted

A server-side Fabric mod for Minecraft 1.20.1. Players need operator permission
level 4 to place command blocks or command-block minecarts, or to change command
block and command-block minecart settings. Operator levels 1 through 3 are denied.

## Build

```sh
./gradlew build
```

The server mod jar is created in `build/libs/`. Install it and Fabric Loader on
the server; Fabric API is not required. Players do not need to install the mod.
