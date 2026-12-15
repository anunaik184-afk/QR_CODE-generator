package de.ksbrwsk.qrcode.model;

/**
 * Parser that formats a {@link QrCodeVideoCall} into its ZXing payload string.
 * <p>
 * Returns the exact video meeting URL provided by the user.
 * The URL should be a valid video meeting link (Google Meet, Zoom, Teams, etc.).
 */
public class QrCodeVideoCallParser extends AbstractQrCodeParser {

    private final QrCodeVideoCall qrCodeVideoCall;

    /**
     * Creates a new parser for the given Video Call model.
     *
     * @param qrCodeVideoCall the Video Call model to parse
     */
    public QrCodeVideoCallParser(QrCodeVideoCall qrCodeVideoCall) {
        this.qrCodeVideoCall = qrCodeVideoCall;
    }

    /**
     * Returns the video meeting URL as-is.
     *
     * @return the formatted Video Call payload string
     */
    @Override
    public String parse() {
        return this.qrCodeVideoCall.getMeetingUrl();
    }
}
