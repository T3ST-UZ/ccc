pipeline {
    agent any

    parameters {
        string(name: 'BASE_URI', defaultValue: 'https://reqres.in', description: 'Base URI API')
        string(name: 'BASE_PATH', defaultValue: '/api', description: 'Base path API')
        string(name: 'API_KEY', defaultValue: '', description: 'API key с app.reqres.in')
        string(name: 'EMAIL', defaultValue: 'eve.holt@reqres.in', description: 'Email для регистрации')
        string(name: 'PASSWORD', defaultValue: 'pistol', description: 'Password для регистрации')
    }

    stages {
        stage('Run API tests') {
            steps {
                withAllureUpload(
                        serverId: 'allure-testops',
                        projectId: '5347',
                        name: '${JOB_NAME} - #${BUILD_NUMBER}',
                        tags: 'api,reqres',
                        results: [[path: 'build/allure-results']]
                ) {
                    sh """
                        chmod +x ./gradlew
                        ./gradlew clean test \\
                          -DbaseUri=${params.BASE_URI} \\
                          -DbasePath=${params.BASE_PATH} \\
                          -DAPI_KEY=${params.API_KEY} \\
                          -DEMAIL=${params.EMAIL} \\
                          -DPASSWORD=${params.PASSWORD}
                    """
                }
            }
        }
    }

    post {
        always {
            allure includeProperties: false,
                    jdk: '',
                    results: [[path: 'build/allure-results']]
        }
    }
}
