#!/bin/bash
echo "========================================"
echo " MongoDB Java Driver Downloader"
echo "========================================"
echo ""

# Create lib directory if it doesn't exist
mkdir -p lib

echo "Downloading MongoDB Java Driver JARs..."
echo ""

# Download MongoDB Driver Sync
echo "Downloading mongodb-driver-sync-4.11.1.jar..."
curl -L -o lib/mongodb-driver-sync-4.11.1.jar \
  https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar

# Download BSON
echo "Downloading bson-4.11.1.jar..."
curl -L -o lib/bson-4.11.1.jar \
  https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar

# Download MongoDB Driver Core
echo "Downloading mongodb-driver-core-4.11.1.jar..."
curl -L -o lib/mongodb-driver-core-4.11.1.jar \
  https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar

echo ""
echo "========================================"
echo " Download Complete!"
echo "========================================"
echo ""
echo "JAR files in lib folder:"
ls -l lib/*.jar

echo ""
