pipeline {
    agent any
    environment {
        DOCKER_IMAGE = "your-dockerhub-username/walmart-app:latest"
    }
    stages {
        stage('Checkout') {
            steps { git 'https://github.com/yourusername/walmart-app.git' }
        }
        stage('Build') {
            steps { sh 'mvn clean package -DskipTests' }
        }
        stage('Docker Build & Push') {
            steps {
                sh "docker build -t $DOCKER_IMAGE backend/"
                sh "docker push $DOCKER_IMAGE"
            }
        }
        stage('Deploy to Kubernetes') {
            steps {
                sh "kubectl apply -f k8s/deployment.yaml"
                sh "kubectl apply -f k8s/service.yaml"
            }
        }
    }
}