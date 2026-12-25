#!/bin/sh
# Needs JDK 25. The stubs folder holds empty stand-ins used only for compiling.
set -e
rm -rf build && mkdir -p build/stubs build/out
javac --release 25 -d build/stubs $(find stubs -name '*.java')
javac --release 25 -cp build/stubs -d build/out $(find src -name '*.java')
cp res/* LICENSE build/out/
jar --create --file build/statueemotes-1.2.0-fabric-26.3.jar -C build/out .
