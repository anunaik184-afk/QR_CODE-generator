package de.ksbrwsk.qrcode.model;

import org.apache.commons.lang3.StringUtils;

/**
 * Parser that formats a {@link QrCodeText} into its ZXing payload string.
 * <p>
 * Returns the exact text provided by the user without any transformation,
 * preserving whitespace, special characters, and Unicode.
 */
public class QrCodeTextParser extends AbstractQrCodeParser {

    private final QrCodeText qrCodeText;

    /**
     * Creates a new parser for the given text model.
     *
     * @param qrCodeText the text model to parse
     */
    public QrCodeTextParser(QrCodeText qrCodeText) {
        this.qrCodeText = qrCodeText;
    }

    /**
     * Returns the exact text without any modification.
     *
     * @return the formatted text payload string
     */
    @Override
    public String parse() {
        return StringUtils.defaultString(this.qrCodeText.getText());
    }
}