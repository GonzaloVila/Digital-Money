#!/bin/sh

file=$1

if [ ! -f $file ]
then
    file=.env
fi


if [ ! -f $file ]
then
    echo "Does not exist $file"
    exit 0
fi

set -a; source $file; set +a