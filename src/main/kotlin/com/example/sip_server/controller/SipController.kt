package com.example.sip_server.controller

import com.example.sip_server.model.SipRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/sip")
class SipController(
    //private val service: SipService
) {

    @PostMapping("/hangup")
    fun hangup(@RequestBody req: SipRequest): ResponseEntity<Void> {
        //service.hangup(req)
        return ResponseEntity.ok().build()
    }
}