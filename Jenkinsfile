pipeline {
	agent any
	tools {
		maven 'mvn'
	}
	parameters {
		choice(name: 'browser', choices: ['chrome', 'firefox', 'opera'], description: 'Browser to run tests on')
		choice(name: 'environment', choices: ['remote', 'local'], description: 'remote = Selenoid/Grid ("docker"/"aws" still accepted as aliases), local = browser on the agent')
		string(name: 'remoteUrl', defaultValue: 'http://host.docker.internal:8080/wd/hub', description: 'Remote (Selenoid) hub URL')
	}
	stages {
		stage('Test') {
			options {
				timeout(time: 30, unit: 'MINUTES')
			}
			steps {
				sh "mvn clean test -Dbrowser=${params.browser ?: 'chrome'} -Denvironment=${params.environment ?: 'remote'} -Dremote.url=${params.remoteUrl ?: 'http://host.docker.internal:8080/wd/hub'} -Dheadless=true"
			}
		}
	}
	post {
		always {
			archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
			allure commandline: 'allure', includeProperties: false, results: [[path: 'target/allure-results']]
		}
	}
}
