#!/usr/bin/env groovy
// Конвеєр CI для калькулятора: лінтер -> компіляція -> unit-тести -> пакування.
pipeline {
    agent any

    tools {
        // Встановлення Maven налаштовано в Manage Jenkins -> Tools
        maven 'Maven 3.9'
    }

    triggers {
        // Запуск збірки за webhook від GitHub (push у сховище)
        githubPush()
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '30'))
    }

    stages {
        stage('Lint (Checkstyle)') {
            steps {
                sh 'mvn -B checkstyle:check'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn -B -Dcheckstyle.skip -DskipTests compile'
            }
        }
        stage('Unit tests') {
            steps {
                sh 'mvn -B -Dcheckstyle.skip test'
            }
            post {
                always {
                    junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: true
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B -Dcheckstyle.skip -DskipTests package'
                archiveArtifacts artifacts: 'calc-app/target/calc-app-*.jar', fingerprint: true
            }
        }
    }

    post {
        always {
            // Звіт лінтера у вигляді таблиці порушень (плагін Warnings Next Generation)
            recordIssues enabledForFailure: true, tools: [checkStyle(pattern: '**/target/checkstyle-result.xml')]
        }
    }
}
