package com.example.thymeleaf.controller

import com.example.thymeleaf_lib.model.Item
import com.example.thymeleaf_lib.service.ItemService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.mvc.support.RedirectAttributes

@Controller
class ItemController(
    private val itemService: ItemService
) {

    @GetMapping("/items")
    fun getAll(
        model: Model,
        @RequestParam(required = false) keyword: String?
    ): String {
        try {
            val items = if (keyword.isNullOrBlank()) {
                itemService.getAllItems()
            } else {
                model.addAttribute("keyword", keyword)
                itemService.searchItemsByName(keyword)
            }

            model.addAttribute("items", items)
        } catch (e: Exception) {
            model.addAttribute("message", e.message)
        }

        return "items"
    }

    @GetMapping("/items/new")
    fun addItem(model: Model): String {
        model.addAttribute("item", Item())
        model.addAttribute("pageTitle", "Create new Item")
        return "item_form"
    }

    @PostMapping("/items/save")
    fun saveItem(
        item: Item,
        redirectAttributes: RedirectAttributes
    ): String {
        try {
            itemService.saveItem(item)
            redirectAttributes.addFlashAttribute(
                "message",
                "The Item has been saved successfully!"
            )
        } catch (e: Exception) {
            redirectAttributes.addFlashAttribute("message", e.message)
        }

        return "redirect:/items"
    }

    @GetMapping("/items/{id}")
    fun editItem(
        @PathVariable id: Long,
        model: Model,
        redirectAttributes: RedirectAttributes
    ): String {
        val item = itemService.getItemById(id)

        return if (item != null) {
            model.addAttribute("item", item)
            model.addAttribute("pageTitle", "Edit Item (ID: $id)")
            "item_form"
        } else {
            redirectAttributes.addFlashAttribute(
                "message",
                "Item not found with id: $id"
            )
            "redirect:/items"
        }
    }

    @GetMapping("/items/delete/{id}")
    fun deleteItem(
        @PathVariable id: Long,
        redirectAttributes: RedirectAttributes
    ): String {
        try {
            itemService.deleteItem(id)
            redirectAttributes.addFlashAttribute(
                "message",
                "The Item with id=$id has been deleted successfully!"
            )
        } catch (e: Exception) {
            redirectAttributes.addFlashAttribute("message", e.message)
        }

        return "redirect:/items"
    }
}
