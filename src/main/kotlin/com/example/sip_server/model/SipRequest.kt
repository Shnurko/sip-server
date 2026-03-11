package com.example.sip_server.model

data class SipRequest(
    val sipDomain: String,
    val sipPort: String,
    val sipAccount: String,
    val sipPassword: String,
    val callId: String
)
