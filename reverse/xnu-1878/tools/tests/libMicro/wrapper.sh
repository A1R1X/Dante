#!/bin/sh

BASENAME=`basename $0`
DIRNAME=`dirname $0`
ARCH=`uname -m`

exec $DIRNAME/../bin-$ARCH/$BASENAME "$@"
