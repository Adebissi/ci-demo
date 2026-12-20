// Bonus : equivalent "Pipeline as code" du job Maven de l'atelier.
// Les noms d'outils doivent correspondre a ceux declares dans
// Administrer Jenkins > Tools (JDK17, MAVEN3).
pipeline {
    agent any
    tools {
        jdk 'JDK17'
        maven 'MAVEN3'
    }
    triggers {
        pollSCM('H/2 * * * *')
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compile') {
            steps { bat 'mvn -B clean compile' }
        }
        stage('Test') {
            steps { bat 'mvn -B test' }
            post {
                always { junit 'target/surefire-reports/*.xml' }
            }
        }
        stage('Package') {
            steps { bat 'mvn -B -DskipTests package' }
            post {
                success { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true }
            }
        }
    }
}
