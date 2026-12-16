pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'javac -Xlint:all Program.java > build.log 2>&1 || true'
                sh 'cat build.log'
            }
        }
    }

    post {
        always {
            recordIssues tools: [java(pattern: 'build.log')]
        }
    }
}