package com.example.thymeleaf_lib.repository

import com.example.thymeleaf_lib.model.Item
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ItemRepository : JpaRepository<Item, Long> {

    fun findByNameContainingIgnoreCase(keyword: String): List<Item>

}