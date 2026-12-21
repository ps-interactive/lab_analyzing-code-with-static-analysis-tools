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
                    echo "===== Running SpotBugs ====="
                    spotbugs -textui \
                    -pluginList /opt/spotbugs-4.8.6/plugin/findsecbugs-plugin-1.14.0.jar \
                    -effort:max \
                    -low \
                    -xml:withMessages \
                    -output spotbugs.xml \
                    Program.class
                    echo "===== spotbugs.xml ====="
                    cat spotbugs.xml
                    echo "===== end ====="
                '''

                recordIssues(
                    tools: [spotBugs(pattern: 'spotbugs.xml')]
                )
            }
        }
    }
}