def call(String ProjectName, String ImageTag, String dockerHubUser){
  withCredentials([usernamePassword(
                    'credentialsId':"dockerHubCred",
                    passwordVariable:"dockerHubPass",
                    usernameVariable:"dockerHubUser")]){
                sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
                sh "docker image tag ${ProjectName}:${ImageTag} ${env.dockerHubUser}/${ProjectName}:${ImageTag}"
                sh "docker push ${env.dockerHubUser}/${ProjectName}:${ImageTag}"
                }
}
