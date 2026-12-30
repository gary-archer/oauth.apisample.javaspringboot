#!/bin/bash

#######################################################
# Free Docker resources after running the API and tests
#######################################################

cd "$(dirname "${BASH_SOURCE[0]}")"

export SERVER_CERT='x'
export SERVER_KEY='x'

cd gateway
docker compose down
