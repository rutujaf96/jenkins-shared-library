def call(String microserviceName, String action, String environment, String ecrRepo, String imageTag, String awsRegion) {
    echo "Executing ${action} for ${microserviceName} in ${environment}..."
    dir("services/${microserviceName}") {
        if (action == 'DEPLOY') {
            sh "./deploy.sh ${environment} ${ecrRepo}:${imageTag} ${awsRegion}"
        } else if (action == 'RESTART') {
            sh "./restart.sh ${environment} ${microserviceName}"
        } else if (action == 'ROLLBACK') {
            sh "./rollback.sh ${environment} ${microserviceName}"
        }
    }
}