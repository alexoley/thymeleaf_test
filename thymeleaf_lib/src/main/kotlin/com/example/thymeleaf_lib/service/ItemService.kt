package com.example.thymeleaf_lib.service

import com.example.thymeleaf_lib.model.Item
import com.example.thymeleaf_lib.repository.ItemRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ItemService(
    private val itemRepository: ItemRepository
)  {
    fun getAllItems(): List<Item> {
        return itemRepository.findAll()
    }

    fun searchItemsByName(keyword: String): List<Item> {
        return itemRepository.findByNameContainingIgnoreCase(keyword)
    }

    fun getItemById(id: Long): Item? {
        return itemRepository.findById(id).orElse(null)
    }

    fun saveItem(item: Item): Item {
        return itemRepository.save(item)
    }

    fun deleteItem(id: Long) {
        if (!itemRepository.existsById(id)) {
            throw IllegalArgumentException("Item not found with id: $id")
        }
        itemRepository.deleteById(id)
    }
}