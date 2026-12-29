#!/bin/bash

#######################################################
# Free Docker resources after running the API and tests
#######################################################

cd "$(dirname "${BASH_SOURCE[0]}")"

docker compose down
