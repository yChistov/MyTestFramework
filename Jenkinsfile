pipeline {
	agent any

	tools {
		// Defined in Jenkins: Manage Jenkins -> Tools (E:\Docker\Jenkins\casc\jenkins.yaml)
		maven 'mvn'
	}

	options {
		timestamps()
		buildDiscarder(logRotator(numToKeepStr: '30'))
		disableConcurrentBuilds()
	}

	parameters {
		// Also declared in the job (casc/jenkins.yaml): used for the SCM checkout of this file
		string(name: 'BRANCH', defaultValue: 'master', description: 'Git branch to test')
		choice(name: 'browser', choices: ['chrome', 'firefox'], description: 'Browser on Selenium Grid')
		choice(name: 'environment', choices: ['remote', 'local'], description: 'remote = Selenium Grid / Selenoid, local = browser on the agent')
		string(name: 'remoteUrl', defaultValue: 'http://host.docker.internal:4444/wd/hub', description: 'Selenium Grid (or Selenoid) hub URL, as seen from the Jenkins agent')
		booleanParam(name: 'selenoid', defaultValue: false, description: 'Hub is Selenoid, not Selenium Grid')
		booleanParam(name: 'headless', defaultValue: false, description: 'Headless browser (off = watch it live in Grid noVNC: http://localhost:7900)')
		string(name: 'suite', defaultValue: 'src/test/resources/testng.xml', description: 'TestNG suite file')
	}

	stages {
		stage('Test') {
			options {
				timeout(time: 30, unit: 'MINUTES')
			}
			steps {
				// On the very first build params are not registered yet, hence the ?: defaults
				sh """
					mvn -B clean test \
						-Dmaven.test.failure.ignore=true \
						-Dtestng.suite=${params.suite ?: 'src/test/resources/testng.xml'} \
						-Dbrowser=${params.browser ?: 'chrome'} \
						-Denvironment=${params.environment ?: 'remote'} \
						-Dremote.url=${params.remoteUrl ?: 'http://host.docker.internal:4444/wd/hub'} \
						-Dremote.selenoid=${params.selenoid ?: false} \
						-Dheadless=${params.headless ?: false}
				"""
			}
		}
	}

	post {
		always {
			// Test failures mark the build UNSTABLE (not FAILED), the report is built in any case
			junit testResults: 'target/surefire-reports/**/*.xml', allowEmptyResults: true
			allure commandline: 'allure', includeProperties: false, jdk: '', results: [[path: 'target/allure-results']]
			archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
		}
	}
}
