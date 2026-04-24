// Called as: notifySlack(webhookUrl: '...', message: '...')

def call(Map params) {
    // Validate required keys
    if (!params.webhookUrl) {
        error "notifySlack: 'webhookUrl' parameter is required"
    }
    if (!params.message) {
        error "notifySlack: 'message' parameter is required"
    }

    def svc = new org.yourteam.NotificationService(this, params.webhookUrl)
    svc.sendSlack(params.message)
}