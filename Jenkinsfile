pipeline {
    agent any
    triggers { pollSCM('H/2 * * * *') }
    stages {
        stage('Build') { steps { bat '"D:\\Tools\\apache-maven-3.10.3\\bin\\mvn.cmd" clean compile' } }
        stage('Static Analysis') {
            steps { bat '"D:\\Tools\\apache-maven-3.10.3\\bin\\mvn.cmd" checkstyle:check' }
        }
        stage('Test') { steps { bat '"D:\\Tools\\apache-maven-3.10.3\\bin\\mvn.cmd" test' } }
        stage('Package') { steps { bat '"D:\\Tools\\apache-maven-3.10.3\\bin\\mvn.cmd" package -DskipTests' } }
    }
    post {
        always { junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml' }
        success { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true }
    }
}
