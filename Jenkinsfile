pipeline {
	agent any
	tools {
		maven 'mvn'
	}
	parameters {
		choice(name: 'browser', choices: ['chrome', 'firefox', 'opera'], description: 'Browser to run tests on')
		choice(name: 'environment', choices: ['docker', 'local', 'aws'], description: 'Test environment')
		string(name: 'selenoidUrl', defaultValue: 'http://host.docker.internal:8080/wd/hub', description: 'Selenoid hub URL')
	}
	stages {
		stage('Test') {
			steps {
				sh "mvn clean test -Dbrowser=${params.browser ?: 'chrome'} -Denvironment=${params.environment ?: 'docker'} -Dselenoid.url=${params.selenoidUrl ?: 'http://host.docker.internal:8080/wd/hub'}"
			}
		}
	}
	post {
		always {
			allure commandline: 'allure', includeProperties: false, results: [[path: 'target/allure-results']]
		}
	}
}
