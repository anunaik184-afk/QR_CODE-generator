package de.ksbrwsk.qrcode.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

/**
 * Model for a Video Call QR code.
 * <p>
 * Accepts a video meeting URL (Google Meet, Zoom, Microsoft Teams, Webex, etc.).
 * When scanned on Android or iPhone, it opens the meeting link in the browser or compatible app.
 * <p>
 * Example meeting URL formats:
 * <ul>
 *   <li>{@code https://meet.google.com/abc-defg-hij}</li>
 *   <li>{@code https://zoom.us/j/123456789}</li>
 *   <li>{@code https://teams.microsoft.com/l/meetup-join/...}</li>
 *   <li>{@code https://meet.jit.si/roomname}</li>
 * </ul>
 */
@Getter
@Setter
@Validated
public class QrCodeVideoCall {

    @NotEmpty
    @Pattern(regexp = "^https?://.+", message = "Please enter a valid video meeting URL (starting with http:// or https://)")
    private String meetingUrl;

    public QrCodeVideoCall() {
    }

    /**
     * Creates a new instance with the given video meeting URL.
     *
     * @param meetingUrl the video meeting URL to encode
     */
    public QrCodeVideoCall(String meetingUrl) {
        this.meetingUrl = meetingUrl;
    }
}
