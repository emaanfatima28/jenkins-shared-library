// Called as: runSonarScan(projectKey: '...', projectName: '...')

def call(Map params) {
    // Validate required keys
    if (!params.projectKey) {
        error "runSonarScan: 'projectKey' parameter is required"
    }
    if (!params.projectName) {
        error "runSonarScan: 'projectName' parameter is required"
    }

    echo "Running SonarQube scan for project: ${params.projectName}"

    withSonarQubeEnv('SonarQube') {
        sh """
            sonar-scanner \
            -Dsonar.projectKey=${params.projectKey} \
            -Dsonar.projectName=${params.projectName} \
            -Dsonar.sources=.
        """
    }
}