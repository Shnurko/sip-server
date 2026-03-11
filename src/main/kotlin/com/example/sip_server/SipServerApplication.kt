package com.example.sip_server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SipServerApplication

fun main(args: Array<String>) {
	runApplication<SipServerApplication>(*args)
}
