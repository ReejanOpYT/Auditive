package com.metrolist.innertubex.extraction.potoken;

import defpackage.gn4;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class WebPageAttestationContext {
    private final String challenge;
    private final String eventId;

    public WebPageAttestationContext(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.challenge = str;
        this.eventId = str2;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public String toString() {
        return gn4.k(this.challenge.length(), this.eventId.length(), "WebPageAttestationContext(challenge=", " chars, eventId=", " chars)");
    }
}
