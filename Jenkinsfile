pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    options {
        skipDefaultCheckout(true)
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo "Branche actuelle : ${env.BRANCH_NAME}"
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Validation Main') {
            when {
                branch 'main'
            }
            steps {
                echo 'Validation de la branche principale'
            }
        }
    }

    post {
        success {
            echo "Succes de la branche ${env.BRANCH_NAME}"
            archiveArtifacts artifacts: 'target/*.jar'
        }

        failure {
            echo "Echec de la branche ${env.BRANCH_NAME}"
        }

        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }
    }
}