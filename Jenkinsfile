pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                // Compile and capture both stdout and stderr into build.log
                sh '''
                    set +e
                    javac -Xlint:all -Xlint:-path Program.java > build.log 2>&1
                    echo "javac exit code: $?"
                    cat build.log
                    exit 0
                '''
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
