def call(String microserviceName) {
    echo "Building Maven project for ${microserviceName}..."
    dir("services/${microserviceName}") {
        sh 'rm -rf target || true'
        
        sh '''
            export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
            export PATH=$JAVA_HOME/bin:$PATH
            
            mvn -B clean test package
        '''
    }
}
