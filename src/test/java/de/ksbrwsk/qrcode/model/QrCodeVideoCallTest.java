package de.ksbrwsk.qrcode.model;

import de.ksbrwsk.qrcode.utils.TestUtils;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BindingResult;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link QrCodeVideoCall} bean validation.
 */
public class QrCodeVideoCallTest {

    @Test
    public void thatQrCodeVideoCallIsValidWithGoogleMeet() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://meet.google.com/abc-defg-hij");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertFalse(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsValidWithZoom() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://zoom.us/j/123456789");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertFalse(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsValidWithTeams() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://teams.microsoft.com/l/meetup-join/abc123");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertFalse(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsValidWithHttp() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("http://meet.jit.si/roomname");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertFalse(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsValidSetter() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall();
        qrCodeVideoCall.setMeetingUrl("https://meet.google.com/abc-defg-hij");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertFalse(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsNotValidNull() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall();
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertTrue(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsNotValidEmpty() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertTrue(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsNotValidInvalidUrl() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("not-a-valid-url");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertTrue(bindingResult.hasErrors());
    }

    @Test
    public void thatQrCodeVideoCallIsNotValidPhoneNumber() {
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("+1 555 1234567");
        BindingResult bindingResult = TestUtils.createBindingResult(qrCodeVideoCall);
        assertTrue(bindingResult.hasErrors());
    }
}
