#!/bin/sh

if [ "x$ACTION" != "xinstallhdrs" ]; then
	ln -sf libsystem_kernel.a "$DSTROOT/usr/local/lib/dyld/libsystem_mach.a"
fi
