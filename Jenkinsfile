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
                sh 'rm -f Program.class'
                sh 'javac Program.java || true'

                sh '''
                    spotbugs -textui \
                    -pluginList /opt/spotbugs-4.8.6/plugin/findsecbugs-plugin-1.14.0.jar \
                    -effort:max \
                    -low \
                    -xml:withMessages \
                    -output spotbugs.xml \
                    . || true
                    echo "===== spotbugs.xml ====="
                    cat spotbugs.xml
                    echo "===== end ====="
                '''

                recordIssues(
                    tools: [spotBugs(pattern: 'spotbugs.xml')], 
                    filters: [excludeType('SQL_NONCONSTANT_STRING_PASSED_TO_EXECUTE')]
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