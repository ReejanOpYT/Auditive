package org.schabi.newpipe.extractor.services.youtube;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class PoTokenResult {
    public final String playerRequestPoToken;
    public final String streamingDataPoToken;
    public final String visitorData;

    public PoTokenResult(String str, String str2, String str3) {
        Objects.requireNonNull(str);
        this.visitorData = str;
        Objects.requireNonNull(str2);
        this.playerRequestPoToken = str2;
        this.streamingDataPoToken = str3;
    }
}
