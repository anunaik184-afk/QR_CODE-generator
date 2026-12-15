package de.ksbrwsk.qrcode.model;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Parser that formats a {@link QrCodeEvent} into an iCalendar (VCALENDAR) payload string.
 * <p>
 * Generates a complete iCalendar VEVENT component compliant with RFC 5545.
 * Includes: UID, DTSTAMP, SUMMARY, LOCATION, DESCRIPTION, DTSTART, DTEND.
 */
public class QrCodeEventParser extends AbstractQrCodeParser {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss");
    private static final DateTimeFormatter DTSTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'");
    private static final ZoneId DEFAULT_ZONE = ZoneId.of("UTC");

    private final QrCodeEvent qrCodeEvent;

    /**
     * Creates a new parser for the given event model.
     *
     * @param qrCodeEvent the event model to parse
     */
    public QrCodeEventParser(QrCodeEvent qrCodeEvent) {
        this.qrCodeEvent = qrCodeEvent;
    }

    /**
     * Formats the event data into a complete VCALENDAR/VEVENT payload string.
     *
     * @return the formatted iCalendar payload string
     */
    @Override
    public String parse() {
        // Format start and end times in UTC for iCalendar
        String dtStart = formatToUtc(qrCodeEvent.getEventStart());
        String dtEnd = formatToUtc(qrCodeEvent.getEventEnd());

        // Generate UID for the event
        String uid = UUID.randomUUID().toString() + "@qr-generator";

        // Generate DTSTAMP (current time in UTC)
        String dtStamp = ZonedDateTime.now(DEFAULT_ZONE).format(DTSTAMP_FORMATTER);

        // Escape special characters for iCalendar
        String summary = escapeIcal(qrCodeEvent.getSummary());
        String location = escapeIcal(qrCodeEvent.getLocation());
        String description = escapeIcal(qrCodeEvent.getDescription());

        StringBuilder builder = new StringBuilder();
        builder.append("BEGIN:VCALENDAR\n");
        builder.append("VERSION:2.0\n");
        builder.append("PRODID:-//QR Generator//Event QR Code//EN\n");
        builder.append("BEGIN:VEVENT\n");
        builder.append("UID:").append(uid).append("\n");
        builder.append("DTSTAMP:").append(dtStamp).append("\n");
        builder.append("SUMMARY:").append(summary).append("\n");

        if (!location.isEmpty()) {
            builder.append("LOCATION:").append(location).append("\n");
        }

        if (!description.isEmpty()) {
            builder.append("DESCRIPTION:").append(description).append("\n");
        }

        builder.append("DTSTART:").append(dtStart).append("\n");
        builder.append("DTEND:").append(dtEnd).append("\n");
        builder.append("END:VEVENT\n");
        builder.append("END:VCALENDAR");

        return builder.toString();
    }

    /**
     * Formats a LocalDateTime to UTC iCalendar format (yyyyMMdd'T'HHmmss).
     *
     * @param dateTime the local date time
     * @return formatted UTC string
     */
    private String formatToUtc(LocalDateTime dateTime) {
        // Assume the input is in system default zone, convert to UTC
        ZonedDateTime zoned = dateTime.atZone(ZoneId.systemDefault()).withZoneSameInstant(DEFAULT_ZONE);
        return zoned.format(DATE_TIME_FORMATTER);
    }

    /**
     * Escapes special characters for iCalendar text values.
     * Per RFC 5545: backslash, comma, semicolon, and newline must be escaped.
     *
     * @param text the text to escape
     * @return escaped text
     */
    private String escapeIcal(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        return text.replace("\\", "\\\\")
                .replace(",", "\\,")
                .replace(";", "\\;")
                .replace("\n", "\\n")
                .replace("\r", "");
    }
}