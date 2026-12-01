def call(String microserviceName, String environment, String ecrRepo, String imageTag, String awsRegion) {
    echo "Deploying ${microserviceName} to ${environment} using Kustomize..."
    
    // set EKS 
    sh "aws eks update-kubeconfig --name eks-${environment} --region ${awsRegion}"
    
    // create all name space
    sh "kubectl apply -f platform/namespaces.yaml"
    
    // set image and name in Kustomize 
    dir("platform/overlays/${environment}") {
        sh """
            kustomize edit set image IMAGE_PLACEHOLDER=${ecrRepo}:${imageTag}
            
            # name change (ex. default-service replace to payment-service)
            kustomize edit set nameprefix ${microserviceName}
            
            # apply on EKS
            kubectl apply -k .
        """
    }
}