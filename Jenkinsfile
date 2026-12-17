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
                // PMD examines source only — no compilation
                sh 'pmd check -d Program.java -R category/java/bestpractices.xml,category/java/security.xml -f text -r pmd-report.txt || true'
                sh 'cat pmd-report.txt || true'

                recordIssues(
                    tools: [pmdParser(pattern: 'pmd-report.txt')]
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