package com.example.aisupport.dto;

import lombok.Builder;

@Builder
public record Item(String text, ItemLang lang, ItemTopic topic) {
}
