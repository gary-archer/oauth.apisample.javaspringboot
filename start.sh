#!/bin/bash

###########################################################################
# A script to download SSL certificates, then build and run the API locally
###########################################################################

cd "$(dirname "${BASH_SOURCE[0]}")"

#
# Restore the development configuration once the API is loaded
#
cp deployment/environments/dev/api.config.json ./api.config.json

#
# Create SSL certificates if required and then configure Java to trust the root CA
#
./certs/create.sh
if [ $? -ne 0 ]; then
  exit 1
fi

#
# Run the API gateway unless we are already running a token handler
#
if [ "$(docker compose ls | grep tokenhandler)" == '' ]; then
  ./gateway/start.sh
  if [ $? -ne 0 ]; then
    exit 1
  fi
fi

#
# Run the previously built API
#
./run_api.sh
if [ $? -ne 0 ]; then
  exit 1
fi
