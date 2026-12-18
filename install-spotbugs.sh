#!/bin/bash
set -e
apt-get update
apt-get install -y wget tar

cd /opt
wget -q https://github.com/spotbugs/spotbugs/releases/download/4.8.6/spotbugs-4.8.6.tgz
tar xzf spotbugs-4.8.6.tgz
rm spotbugs-4.8.6.tgz

chmod +x /opt/spotbugs-4.8.6/bin/spotbugs
ln -sf /opt/spotbugs-4.8.6/bin/spotbugs /usr/local/bin/spotbugs

mkdir -p /opt/spotbugs-4.8.6/plugin
wget -q -O /opt/spotbugs-4.8.6/plugin/findsecbugs-plugin-1.14.0.jar \
  https://repo1.maven.org/maven2/com/h3xstream/findsecbugs/findsecbugs-plugin/1.14.0/findsecbugs-plugin-1.14.0.jar

echo "SpotBugs + FindSecBugs installed"
spotbugs -version