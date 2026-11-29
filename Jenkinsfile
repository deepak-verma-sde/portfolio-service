
pipeline {

    agent any

    environment {
        DOCKER_IMAGE = 'deepak2222002/portfolio-service:1.0'
        CONTAINER_NAME = 'portfolio-service'
        DOCKER_NETWORK = 'db-network'

        APP_PORT = '8091'
        HOST_PORT = '8091'
        
        CORS_ALLOWED_ORIGINS = 'http://localhost:3000,http://localhost:8090,http://localhost:8081,http://192.168.31.184,https://yourdomain.com'
    }

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build JAR') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t "$DOCKER_IMAGE" .
                '''
            }
        }

        stage('Docker Login & Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    sh '''
                        set +x

                        echo "$DOCKER_PASSWORD" | docker login \
                            -u "$DOCKER_USERNAME" \
                            --password-stdin

                        docker push "$DOCKER_IMAGE"

                        docker logout
                    '''
                }
            }
        }

      stage('Deploy Docker Container') {

			    steps {
			
			        withCredentials([
			            usernamePassword(
			                credentialsId: 'db-remoteuser',
			                usernameVariable: 'DB_USERNAME',
			                passwordVariable: 'DB_PASSWORD'
			            )
			        ]) {
			
			            sh '''
			                set +x
			
			                docker pull "$DOCKER_IMAGE"
			
			                docker rm -f "$CONTAINER_NAME" || true
			
			                docker network inspect "$DOCKER_NETWORK" \
			                    >/dev/null 2>&1 || \
			                docker network create "$DOCKER_NETWORK"
			
			                docker run -d \
			                    --name "$CONTAINER_NAME" \
			                    --restart unless-stopped \
			                    --network "$DOCKER_NETWORK" \
			                    -p "$HOST_PORT:$APP_PORT" \
			                    -e CORS_ALLOWED_ORIGINS="$CORS_ALLOWED_ORIGINS" \
			                    -e KAFKA_BOOTSTRAP_SERVERS="kafka:29092" \
			                    "$DOCKER_IMAGE"
			            '''
			        }
			    }
			}

        stage('Verify Deployment') {
            steps {
                sh '''
                    echo "Checking container status..."

                    docker ps --filter "name=$CONTAINER_NAME"

                    sleep 10

                    docker inspect \
                        -f '{{.State.Status}}' "$CONTAINER_NAME"

                    docker logs --tail 50 "$CONTAINER_NAME"

                    echo "Checking application port..."

                '''
            }
        }
    }

    post {
        success {
            echo 'Portfolio Service deployed successfully on port 8091!'
        }

        failure {
            echo 'Docker deployment failed!'
        }

        always {
            echo 'Pipeline execution completed.'
        }
    }
}
