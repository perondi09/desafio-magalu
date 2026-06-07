package perondi.magalums.entity;

import lombok.Getter;

@Getter
public enum ChannelType {
    EMAIL(1, "Email"),
    SMS(2, "SMS"),
    PUSH(3, "Push"),
    WHATSAPP(4, "WhatsApp");

    private final long id;
    private final String description;

    ChannelType(long id, String description) {
        this.id = id;
        this.description = description;
    }
}

