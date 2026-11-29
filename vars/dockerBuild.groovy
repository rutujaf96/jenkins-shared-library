def call(String microserviceName, String ecrRepo, String imageTag, String awsRegion) {
    echo "Building and Pushing Docker image for ${microserviceName}..."
    dir("services/${microserviceName}") {
        sh "docker build -t ${ecrRepo}:${imageTag} ."
        sh """
            aws ecr get-login-password --region ${awsRegion} | docker login --username AWS --password-stdin ${ecrRepo}
            docker push ${ecrRepo}:${imageTag}
        """
    }
}