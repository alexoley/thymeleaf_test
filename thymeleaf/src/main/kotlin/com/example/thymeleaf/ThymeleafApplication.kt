package com.example.thymeleaf

import com.example.thymeleaf_lib.config.ItemConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Import
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@Import(ItemConfig::class)
@SpringBootApplication
@EnableJpaRepositories(basePackages = ["com.example.thymeleaf_lib.repository"])
@EntityScan(basePackages = ["com.example.thymeleaf_lib.model"])
class ThymeleafApplication

fun main(args: Array<String>) {
	runApplication<ThymeleafApplication>(*args)
}
