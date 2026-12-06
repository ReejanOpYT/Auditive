package com.metrolist.innertubex.extraction;

import defpackage.g21;
import defpackage.gn4;
import defpackage.oj5;
import defpackage.ua3;
import defpackage.wv6;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class PoTokenResult {
    private final String playerRequestToken;
    private final String streamingDataToken;
    private final String visitorData;

    public PoTokenResult(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.playerRequestToken = str;
        this.streamingDataToken = str2;
        this.visitorData = str3;
    }

    public static /* synthetic */ PoTokenResult copy$default(PoTokenResult poTokenResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = poTokenResult.playerRequestToken;
        }
        if ((i & 2) != 0) {
            str2 = poTokenResult.streamingDataToken;
        }
        if ((i & 4) != 0) {
            str3 = poTokenResult.visitorData;
        }
        return poTokenResult.copy(str, str2, str3);
    }

    private final String presence(String str) {
        return wv6.f0(str) ? "missing" : "present";
    }

    public final String component1() {
        return this.playerRequestToken;
    }

    public final String component2() {
        return this.streamingDataToken;
    }

    public final String component3() {
        return this.visitorData;
    }

    public final PoTokenResult copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new PoTokenResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoTokenResult)) {
            return false;
        }
        PoTokenResult poTokenResult = (PoTokenResult) obj;
        return ua3.m(this.playerRequestToken, poTokenResult.playerRequestToken) && ua3.m(this.streamingDataToken, poTokenResult.streamingDataToken) && ua3.m(this.visitorData, poTokenResult.visitorData);
    }

    public final String getPlayerRequestToken() {
        return this.playerRequestToken;
    }

    public final String getStreamingDataToken() {
        return this.streamingDataToken;
    }

    public final String getVisitorData() {
        return this.visitorData;
    }

    public int hashCode() {
        return this.visitorData.hashCode() + gn4.d(this.playerRequestToken.hashCode() * 31, 31, this.streamingDataToken);
    }

    public String toString() {
        String strPresence = presence(this.playerRequestToken);
        String strPresence2 = presence(this.streamingDataToken);
        return oj5.o(g21.u("PoTokenResult(playerRequestToken=", strPresence, ", streamingDataToken=", strPresence2, ", visitorData="), presence(this.visitorData), ")");
    }
}
