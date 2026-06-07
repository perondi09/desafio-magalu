package perondi.magalums.entity;

import lombok.Getter;

@Getter
public enum StatusType {
    PENDING(1, "Pending"),
    SUCCESS(2, "Success"),
    ERROR(3, "Error"),
    CANCELED(4, "Canceled");

    private final long id;
    private final String description;

    StatusType(long id, String description) {
        this.id = id;
        this.description = description;
    }
}
