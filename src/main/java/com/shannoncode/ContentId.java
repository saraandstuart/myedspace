package com.shannoncode;

import java.util.Objects;
import java.util.UUID;

public record ContentId(UUID value) {
    public ContentId {
        Objects.requireNonNull(value);
    }
}
