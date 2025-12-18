package com.bomfim.spring.model;


import org.jspecify.annotations.Nullable;

public record Application(String name, long threadId, @Nullable Boolean isVirtualThread) {
}
