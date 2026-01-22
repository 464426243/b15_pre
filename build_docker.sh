#!/bin/bash
NAMESPACE="${1:-codebase_b15_app}"
docker build -t "$NAMESPACE" .