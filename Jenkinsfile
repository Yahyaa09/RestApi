pipeline {
    agent any

    tools {
        maven 'maven-3'
    }

    stages {
        stage('build ') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
}
