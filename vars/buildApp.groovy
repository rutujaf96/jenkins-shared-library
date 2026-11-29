def call(String microserviceName) {
    echo "Building Maven project for ${microserviceName}..."
    dir("services/${microserviceName}") {
        sh 'rm -rf target || true' 
        sh 'mvn -B clean test package'
    }
}
