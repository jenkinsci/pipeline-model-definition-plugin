pipeline {
    agent any
    stages {
        stage('Initialize') {
            options { runOnRestart() }
            when { expression { env.BUILD_NUMBER != '4' } }
            steps {
                echo 'Initializing workspace'
                script {
                    if (env.BUILD_NUMBER == '3') {
                        error 'Initialization failed'
                    }
                }
            }
        }
        stage('Build') {
            steps { echo 'Building artifact' }
        }
        stage('Deploy') {
            steps { echo 'Deploying artifact' }
        }
    }
}
