docker run -d --name jenkins ^
  -p 8080:8080 -p 50000:50000 ^
  -e JAVA_OPTS="-Dhudson.plugins.git.GitSCM.ALLOW_LOCAL_CHECKOUT=true" ^
  -v D:\volumes\salab:/var/jenkins_home ^
  -v D:\code\salab:/opt/code/salab:ro ^
  -v D:\volumes\spotbugs:/opt/spotbugs ^
  jenkins/jenkins:lts-jdk21