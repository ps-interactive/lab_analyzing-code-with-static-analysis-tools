pipeline {
    agent any

    stages {
        stage('Build') {
           steps {
                sh 'javac -Xlint:all Program.java 2>&1 | tee build.log'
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