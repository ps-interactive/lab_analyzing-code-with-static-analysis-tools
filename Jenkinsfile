pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh '''
                    set +e
                    javac -Xlint:all -Xlint:-path Program.java >build.log 2>&1 || true
                    echo "----- build.log contents -----"
                    cat build.log || true
                    echo "----- end build.log -----"
                    # also copy to console in case file is empty
                    javac -Xlint:all -Xlint:-path Program.java || true
                    exit 0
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