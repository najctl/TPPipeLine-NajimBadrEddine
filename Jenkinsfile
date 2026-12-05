pipeline {
    agent any

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('maven') {
                    sh 'mvn -B clean compile'
                }
            }
        }

        stage('Test') {
            steps {
                dir('maven') {
                    sh 'mvn -B test'
                }
            }
            post {
                always {
                    junit 'maven/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                dir('maven') {
                    sh 'mvn -B package -DskipTests'
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Run') {
            steps {
                dir('maven') {
                    sh 'java -jar target/calculator.jar'
                }
            }
        }
    }

    post {
        success { echo 'Pipeline termine avec succes.' }
        failure { echo 'Le pipeline a echoue.' }
    }
}
