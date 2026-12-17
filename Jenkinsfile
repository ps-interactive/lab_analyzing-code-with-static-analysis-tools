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
                sh '''
                    pmd check -d Program.java \
                    -R category/java/bestpractices.xml,category/java/security.xml \
                    -f xml \
                    -r pmd-report.xml || true
                    cat pmd-report.xml || true
                '''
                recordIssues(
                    tools: [pmdParser(pattern: 'pmd-report.xml')]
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