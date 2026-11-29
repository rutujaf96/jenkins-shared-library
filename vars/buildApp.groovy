def call(String microserviceName) {
    echo "Building Maven project for ${microserviceName}..."
    dir("services/${microserviceName}") {
        sh 'mvn -B clean test package'
    }
}