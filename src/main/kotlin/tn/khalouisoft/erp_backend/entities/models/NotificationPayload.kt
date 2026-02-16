package tn.khalouisoft.erp_backend.entities.models

data class NotificationPayload(
    val severity: String,   // error | warning | info | success
    val title:    String,
    val message:  String,
    val link:     String = "/"
)
