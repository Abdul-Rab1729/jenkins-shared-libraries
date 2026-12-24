def call(String ProjectName, String ImageTag, String DockerHubUser, String DockerContext) {
    sh "docker build -t ${DockerHubUser}/${ProjectName}:${ImageTag} ${DockerContext}"
}
