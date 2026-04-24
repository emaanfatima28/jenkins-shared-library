// Called as: buildAndPushImage(registry: '...', name: '...', tag: '...')

def call(Map params) {
    // Validate required keys
    if (!params.registry) {
        error "buildAndPushImage: 'registry' parameter is required"
    }
    if (!params.name) {
        error "buildAndPushImage: 'name' parameter is required"
    }
    if (!params.tag) {
        error "buildAndPushImage: 'tag' parameter is required"
    }

    def helper = new org.yourteam.DockerHelper(this, params.registry)
    helper.buildImage(params.name, params.tag)
    helper.pushImage(params.name, params.tag)
}