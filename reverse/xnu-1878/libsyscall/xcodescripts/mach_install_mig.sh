#!/bin/sh

cd $OBJROOT

[ "$RC_ProjectName" == "Libmach_Sim" ] && DSTROOT="$DSTROOT$SDKROOT"

MIG=`xcrun -sdk "$SDKROOT" -find mig`
MIGCC=`xcrun -sdk "$SDKROOT" -find cc`
export MIGCC
MIG_DEFINES="-DLIBSYSCALL_INTERFACE"
MIG_HEADER_DST="$DSTROOT/usr/include/mach"
SERVER_HEADER_DST="$DSTROOT/usr/include/servers"
MACHINE_ARCH=`echo $ARCHS | cut -d' ' -f 1`
SRC="$SRCROOT/mach"

MIGS="clock.defs
	clock_priv.defs
	clock_reply.defs
	exc.defs
	host_priv.defs
	host_security.defs
	ledger.defs
	lock_set.defs
	mach_port.defs
	mach_host.defs
	mach_vm.defs
	processor.defs
	processor_set.defs
	vm_map.defs"

MIGS_ARCH="thread_act.defs
	task.defs"

SERVER_HDRS="key_defs.h
	ls_defs.h
	netname_defs.h
	nm_defs.h"

mkdir -p $SERVER_HEADER_DST
for hdr in $SERVER_HDRS; do
	install -o 0 -c -m 444 $SRC/servers/$hdr $SERVER_HEADER_DST
done

$MIG -arch $MACHINE_ARCH -header "$SERVER_HEADER_DST/netname.h" $SRC/servers/netname.defs

mkdir -p $MIG_HEADER_DST

for mig in $MIGS; do
	MIG_NAME=`basename $mig .defs`
	$MIG -arch $MACHINE_ARCH -cc $MIGCC -header "$MIG_HEADER_DST/$MIG_NAME.h" $MIG_DEFINES $SRC/$mig
done

ARCHS=`echo $ARCHS | sed -e 's/armv./arm/g'`
for arch in $ARCHS; do
	MIG_ARCH_DST="$MIG_HEADER_DST/$arch"

	mkdir -p $MIG_ARCH_DST

	for mig in $MIGS_ARCH; do
		MIG_NAME=`basename $mig .defs`
		$MIG -arch $MACHINE_ARCH -cc $MIGCC -header "$MIG_ARCH_DST/$MIG_NAME.h" $MIG_DEFINES $SRC/$mig
	done	
done
