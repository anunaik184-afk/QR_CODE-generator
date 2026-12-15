package de.ksbrwsk.qrcode.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Model for a calendar event QR code (iCalendar / VCALENDAR format).
 * <p>
 * Supports full iCalendar (RFC 5545) event generation including:
 * UID, DTSTAMP, SUMMARY, LOCATION, DESCRIPTION, DTSTART, DTEND.
 */
@Getter
@Setter
@Validated
public class QrCodeEvent {
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime eventStart = LocalDateTime.now().withMinute(0);

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime eventEnd = LocalDateTime.now().plusHours(1).withMinute(0);

    @NotEmpty
    private String summary = "";

    private String location = "";

    private String description = "";

    /**
     * Creates a new event instance with all fields specified.
     *
     * @param eventStart  start date and time of the event
     * @param eventEnd    end date and time of the event
     * @param summary     short summary / title of the event
     * @param location    location of the event
     * @param description event description (optional)
     */
    public QrCodeEvent(LocalDateTime eventStart, LocalDateTime eventEnd, String summary, String location, String description) {
        this.eventStart = eventStart;
        this.eventEnd = eventEnd;
        this.summary = summary;
        this.location = location;
        this.description = description;
    }

    public QrCodeEvent() {
    }
}