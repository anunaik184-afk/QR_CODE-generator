package de.ksbrwsk.qrcode.model;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

/**
 * Model for a plain text QR code.
 * <p>
 * Encodes the exact text provided by the user without any transformation.
 * Supports multiline text, special characters, and Unicode.
 */
@Getter
@Setter
@Validated
public class QrCodeText {

    @NotEmpty
    private String text = "";

    public QrCodeText() {
    }

    /**
     * Creates a new instance with the given text.
     *
     * @param textToBeEncoded the text to encode
     */
    public QrCodeText(String textToBeEncoded) {
        this.text = textToBeEncoded;
    }
}