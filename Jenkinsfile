pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                // Compile and capture warnings to a log file
                sh 'javac -Xlint:all -Xlint:-path Program.java > build.log 2>&1 || true'
            }
        }
    }

    post {
        always {
            recordIssues(
                enabledForFailure: true,
                tools: [java(pattern: 'build.log')]
            )
        }
    }
}