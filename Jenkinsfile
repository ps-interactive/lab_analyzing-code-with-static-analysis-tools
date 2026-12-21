pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                deleteDir()          // wipes the entire workspace
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'javac -Xlint:all Program.java || true'
            }
        }
    }
}