package de.ksbrwsk.qrcode.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link QrCodeVideoCallParser}.
 */
public class QrCodeVideoCallParserTests {

    @Test
    public void thatParseVideoCallGoogleMeetPasses() {
        String expected = "https://meet.google.com/abc-defg-hij";
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://meet.google.com/abc-defg-hij");
        assertEquals(expected, new QrCodeVideoCallParser(qrCodeVideoCall).parse());
    }

    @Test
    public void thatParseVideoCallZoomPasses() {
        String expected = "https://zoom.us/j/123456789";
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://zoom.us/j/123456789");
        assertEquals(expected, new QrCodeVideoCallParser(qrCodeVideoCall).parse());
    }

    @Test
    public void thatParseVideoCallTeamsPasses() {
        String expected = "https://teams.microsoft.com/l/meetup-join/abc123";
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("https://teams.microsoft.com/l/meetup-join/abc123");
        assertEquals(expected, new QrCodeVideoCallParser(qrCodeVideoCall).parse());
    }

    @Test
    public void thatParseVideoCallWithHttpPasses() {
        String expected = "http://meet.jit.si/roomname";
        QrCodeVideoCall qrCodeVideoCall = new QrCodeVideoCall("http://meet.jit.si/roomname");
        assertEquals(expected, new QrCodeVideoCallParser(qrCodeVideoCall).parse());
    }
}
