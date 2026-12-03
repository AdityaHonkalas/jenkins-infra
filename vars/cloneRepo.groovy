def call(String url, String relative_target_dir, String branch="*/master"){
    script {
            def remote = [url: url]
            if (url.contains('github.ibm.com')) {
                remote.credentialsId = 'ibm-github'
                if (url.startsWith('git@') || url.startsWith('ssh://')) {
                    sh(returnStdout:false, script: '''mkdir -p ~/.ssh; ssh-keyscan github.ibm.com >> ~/.ssh/known_hosts || true''')
                }
            }
            checkout([$class: 'GitSCM', branches: [[name: branch]], doGenerateSubmoduleConfigurations: false, extensions: [[$class: 'RelativeTargetDirectory', relativeTargetDir: relative_target_dir], [$class: 'CleanBeforeCheckout'], [$class: 'CloneOption', depth: 0, noTags: false, reference: '', shallow: false, timeout: 20]], submoduleCfg: [], userRemoteConfigs: [remote]])
    }
}
