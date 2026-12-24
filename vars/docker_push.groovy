
def call(String ProjectName, String ImageTag, String dockerHubUser) {
    withCredentials([usernamePassword(
        credentialsId: "docker",
        passwordVariable: "dockerHubPass",
        usernameVariable: "dockerHubUser"
    )]) {
        sh "echo '${env.dockerHubPass}' | docker login -u '${env.dockerHubUser}' --password-stdin"

        sh "docker push ${env.dockerHubUser}/${ProjectName}:${ImageTag}"
    }
}

