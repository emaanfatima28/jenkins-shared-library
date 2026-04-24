package org.yourteam

class DockerHelper implements Serializable {

    def script      
    String registry 

    DockerHelper(def script, String registry) {
        this.script = script
        this.registry = registry
    }

    def buildImage(String name, String tag) {
        script.echo "Building Docker image: ${name}:${tag}"
        script.sh "docker build -t ${name}:${tag} ."
    }

    def pushImage(String name, String tag) {
        script.echo "Pushing Docker image: ${name}:${tag} to ${registry}"
        script.sh "docker tag ${name}:${tag} ${registry}/${name}:${tag}"
        script.sh "docker push ${registry}/${name}:${tag}"
    }
}