package com.example.greetingconfigservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GreetingConfigServiceApplication

fun main(args: Array<String>) {
    runApplication<GreetingConfigServiceApplication>(*args)
}
