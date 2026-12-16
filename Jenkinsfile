pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                // Compile with linting so unused-variable and other warnings appear
                sh 'javac -Xlint:all -Xlint:-path Program.java 2>&1 | tee build.log'
            }
        }
    }

    post {
        always {
            // Collect compiler warnings with warnings-ng
            recordIssues(
                enabledForFailure: true,
                tools: [java(pattern: 'build.log')]
            )
        }
    }
}
