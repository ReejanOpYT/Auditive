package com.metrolist.innertubex.extraction.potoken;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class IntegrityTokenData {
    private final long lifetimeSeconds;
    private final String tokenJavaScript;

    public IntegrityTokenData(String str, long j) {
        str.getClass();
        this.tokenJavaScript = str;
        this.lifetimeSeconds = j;
    }

    public final long getLifetimeSeconds() {
        return this.lifetimeSeconds;
    }

    public final String getTokenJavaScript() {
        return this.tokenJavaScript;
    }

    public String toString() {
        return "IntegrityTokenData(tokenJavaScript=" + this.tokenJavaScript.length() + " chars, lifetimeSeconds=" + this.lifetimeSeconds + ")";
    }
}
