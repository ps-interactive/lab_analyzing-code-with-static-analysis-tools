pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                deleteDir()          // wipes the entire workspace
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'javac -Xlint:all Program.java || true'
            }
        }
        stage('Static Analysis') {
            steps {
                sh 'rm -f Program.class'
                sh 'javac Program.java'
                sh 'ls -l Program.class'          // confirm the class file exists

                sh '''
                    /opt/spotbugs-4.8.6/bin/spotbugs -textui \
                    -pluginList /opt/spotbugs-4.8.6/plugin/findsecbugs-plugin-1.14.0.jar \
                    -effort:max \
                    -low \
                    -xml:withMessages \
                    -output spotbugs.xml \
                    Program.class || true
                    cat spotbugs.xml || true
                '''

                recordIssues(
                    tools: [spotBugs(pattern: 'spotbugs.xml')]
                )
            }
        }
    }
}