pipeline {
    agent any

    tools {
        maven 'maven-3'
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        EC2_HOST = '3.25.63.174'
        EC2_USER = 'ec2-user'
        JAR_NAME = 'RestApi-0.0.1-SNAPSHOT.jar'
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

        stage('Deploy') {
            steps {
                withCredentials([sshUserPrivateKey(credentialsId: 'ec2-ssh-key', keyFileVariable: 'SSH_KEY')]) {
                    sh '''
                        ssh -i "$SSH_KEY" -o StrictHostKeyChecking=accept-new $EC2_USER@$EC2_HOST sudo systemctl stop RestApi
                        scp -i "$SSH_KEY" -o StrictHostKeyChecking=accept-new target/$JAR_NAME $EC2_USER@$EC2_HOST:/home/ec2-user/app/$JAR_NAME
                        ssh -i "$SSH_KEY" -o StrictHostKeyChecking=accept-new $EC2_USER@$EC2_HOST sudo systemctl start RestApi
                    '''
                }
            }
        }
    }
}
