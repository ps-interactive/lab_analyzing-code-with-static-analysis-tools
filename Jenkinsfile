pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Static Analysis') {
            steps {
                // SpotBugs needs .class files, so compile first
                sh 'javac Program.java || true'

                // Run SpotBugs with the FindSecBugs plugin
                sh '''
                    spotbugs -textui \
                      -pluginList /opt/spotbugs-4.8.6/plugin/findsecbugs-plugin-1.14.0.jar \
                      -xml:withMessages \
                      -output spotbugs.xml \
                      . || true
                    cat spotbugs.xml || true
                '''

                recordIssues(
                    tools: [spotBugs(pattern: 'spotbugs.xml')]
                )
            }
        }

        stage('Build') {
            steps {
                sh 'javac -Xlint:all Program.java || true'
            }
        }
    }
}