package org.truskovski.is1lab.store.dto;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record ApiStatus(String message) {
}
