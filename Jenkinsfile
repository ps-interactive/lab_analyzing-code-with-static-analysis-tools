pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                script {
                    def proc = "javac -Xlint:all -Xlint:-path Program.java".execute()
                    proc.waitFor()
                    def output = proc.err.text + proc.in.text
                    writeFile file: 'build.log', text: output
                    echo output
                }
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