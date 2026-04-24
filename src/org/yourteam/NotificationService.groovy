package org.yourteam

class NotificationService implements Serializable {

    def script         
    String webhookUrl  

    NotificationService(def script, String webhookUrl) {
        this.script = script
        this.webhookUrl = webhookUrl
    }

    def sendSlack(String message) {
        script.echo "Sending Slack notification: ${message}"
        script.sh """
            curl -X POST -H 'Content-type: application/json' \
            --data '{"text":"${message}"}' \
            ${webhookUrl}
        """
    }

    def sendEmail(String to, String subject, String body) {
        script.echo "Sending email to: ${to}"
        script.mail(
            to: to,
            subject: subject,
            body: body
        )
    }
}