package com.example.medify.domain.mapper

import com.example.medify.domain.model.BankObat
import com.example.medify.domain.model.BankObatDto
import java.time.Instant


object BankObatMapper {
    fun map(dto: BankObatDto, imageUrlResolver: (String?) -> String?): BankObat =
        BankObat (
            id = dto.id,
            title = dto.title,
            description = dto.description,
            imageUrl = imageUrlResolver(dto.image_url),
            createdAt = Instant.parse(dto.created_at)
        )
}