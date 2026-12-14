package com.asterism.cellstore_server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CellstoreServerApplication

fun main(args: Array<String>) {
	runApplication<CellstoreServerApplication>(*args)
}
