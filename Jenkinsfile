pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh '''
                    javac -Xlint:all -Xlint:-path Program.java 2>&1 | tee build.log
                '''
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