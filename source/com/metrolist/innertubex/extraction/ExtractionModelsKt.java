package com.metrolist.innertubex.extraction;

import defpackage.gn4;
import defpackage.wv6;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtractionModelsKt {
    public static final String diagnosticSummary(ContentHints contentHints) {
        contentHints.getClass();
        Boolean boolIsExplicit = contentHints.isExplicit();
        Boolean boolIsKidsContent = contentHints.isKidsContent();
        Boolean boolIsAgeRestricted = contentHints.isAgeRestricted();
        Boolean boolIsLive = contentHints.isLive();
        Boolean boolIsUploaded = contentHints.isUploaded();
        Boolean boolIsLocal = contentHints.isLocal();
        boolean z = contentHints.getEndpointParams() != null;
        boolean wantVideo = contentHints.getWantVideo();
        String playbackClientOverrideId = contentHints.getPlaybackClientOverrideId();
        boolean sabrFirst = contentHints.getSabrFirst();
        Integer maxVideoHeight = contentHints.getMaxVideoHeight();
        boolean allowHls = contentHints.getAllowHls();
        boolean allowSabr = contentHints.getAllowSabr();
        boolean allowBoundedRange = contentHints.getAllowBoundedRange();
        StringBuilder sb = new StringBuilder("{explicit=");
        sb.append(boolIsExplicit);
        sb.append(", kids=");
        sb.append(boolIsKidsContent);
        sb.append(", ageRestricted=");
        sb.append(boolIsAgeRestricted);
        sb.append(", live=");
        sb.append(boolIsLive);
        sb.append(", uploaded=");
        sb.append(boolIsUploaded);
        sb.append(", local=");
        sb.append(boolIsLocal);
        sb.append(", endpointParamsPresent=");
        gn4.B(sb, z, ", wantVideo=", wantVideo, ", clientOverride=");
        sb.append(playbackClientOverrideId);
        sb.append(", sabrFirst=");
        sb.append(sabrFirst);
        sb.append(", maxVideoHeight=");
        sb.append(maxVideoHeight);
        sb.append(", allowHls=");
        sb.append(allowHls);
        sb.append(", allowSabr=");
        sb.append(allowSabr);
        sb.append(", allowBoundedRange=");
        sb.append(allowBoundedRange);
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String presence(String str) {
        return (str == null || wv6.f0(str)) ? "missing" : "present";
    }
}
