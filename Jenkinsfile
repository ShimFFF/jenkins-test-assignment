pipeline {
    agent any

    environment {
        // 한글 출력 깨짐 방지 및 UTF-8 인코딩
        JAVA_TOOL_OPTIONS = "-Dfile.encoding=UTF-8"
    }

    stages {
        stage('Checkout') {
            steps {
                echo '소스 코드 체크아웃 중...'
                git branch: 'main', url: 'https://github.com/ShimFFF/jenkins-test-assignment.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Gradle 빌드 중...'
                sh 'chmod +x gradlew'
                sh './gradlew clean build'
            }
        }

        stage('Test') {
            steps {
                echo '단위 테스트 실행 중...'
                sh './gradlew test'
            }
        }

        stage('Report') {
            steps {
                echo '테스트 리포트 수집 중...'
                junit '**/build/test-results/test/*.xml'
            }
        }
    }

    post {
        success {
            echo '빌드 및 테스트 성공!'
        }
        failure {
            echo '빌드 실패 — 로그를 확인하세요.'
        }
    }
}
