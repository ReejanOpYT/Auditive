package com.metrolist.innertubex.extraction;

import defpackage.gn4;
import defpackage.ua3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ContentHints {
    private boolean allowBoundedRange;
    private boolean allowHls;
    private boolean allowSabr;
    private final String endpointParams;
    private final Boolean isAgeRestricted;
    private final Boolean isExplicit;
    private final Boolean isKidsContent;
    private final Boolean isLive;
    private final Boolean isLocal;
    private final Boolean isUploaded;
    private final Integer maxVideoHeight;
    private final String playbackClientOverrideId;
    private final boolean sabrFirst;
    private final boolean wantVideo;

    public /* synthetic */ ContentHints(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, boolean z, String str2, boolean z2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2, (i & 4) != 0 ? null : bool3, (i & 8) != 0 ? null : bool4, (i & 16) != 0 ? null : bool5, (i & 32) != 0 ? null : bool6, (i & 64) != 0 ? null : str, (i & Token.CASE) != 0 ? false : z, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : num);
    }

    public static /* synthetic */ ContentHints copy$default(ContentHints contentHints, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, boolean z, String str2, boolean z2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = contentHints.isExplicit;
        }
        if ((i & 2) != 0) {
            bool2 = contentHints.isKidsContent;
        }
        if ((i & 4) != 0) {
            bool3 = contentHints.isAgeRestricted;
        }
        if ((i & 8) != 0) {
            bool4 = contentHints.isLive;
        }
        if ((i & 16) != 0) {
            bool5 = contentHints.isUploaded;
        }
        if ((i & 32) != 0) {
            bool6 = contentHints.isLocal;
        }
        if ((i & 64) != 0) {
            str = contentHints.endpointParams;
        }
        if ((i & Token.CASE) != 0) {
            z = contentHints.wantVideo;
        }
        if ((i & 256) != 0) {
            str2 = contentHints.playbackClientOverrideId;
        }
        if ((i & 512) != 0) {
            z2 = contentHints.sabrFirst;
        }
        if ((i & 1024) != 0) {
            num = contentHints.maxVideoHeight;
        }
        boolean z3 = z2;
        Integer num2 = num;
        boolean z4 = z;
        String str3 = str2;
        Boolean bool7 = bool6;
        String str4 = str;
        Boolean bool8 = bool5;
        Boolean bool9 = bool3;
        return contentHints.copy(bool, bool2, bool9, bool4, bool8, bool7, str4, z4, str3, z3, num2);
    }

    public static /* synthetic */ ContentHints withStreamCapabilities$default(ContentHints contentHints, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        return contentHints.withStreamCapabilities(z, z2, z3);
    }

    public final Boolean component1() {
        return this.isExplicit;
    }

    public final boolean component10() {
        return this.sabrFirst;
    }

    public final Integer component11() {
        return this.maxVideoHeight;
    }

    public final Boolean component2() {
        return this.isKidsContent;
    }

    public final Boolean component3() {
        return this.isAgeRestricted;
    }

    public final Boolean component4() {
        return this.isLive;
    }

    public final Boolean component5() {
        return this.isUploaded;
    }

    public final Boolean component6() {
        return this.isLocal;
    }

    public final String component7() {
        return this.endpointParams;
    }

    public final boolean component8() {
        return this.wantVideo;
    }

    public final String component9() {
        return this.playbackClientOverrideId;
    }

    public final ContentHints copy(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, boolean z, String str2, boolean z2, Integer num) {
        return new ContentHints(bool, bool2, bool3, bool4, bool5, bool6, str, z, str2, z2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentHints)) {
            return false;
        }
        ContentHints contentHints = (ContentHints) obj;
        return ua3.m(this.isExplicit, contentHints.isExplicit) && ua3.m(this.isKidsContent, contentHints.isKidsContent) && ua3.m(this.isAgeRestricted, contentHints.isAgeRestricted) && ua3.m(this.isLive, contentHints.isLive) && ua3.m(this.isUploaded, contentHints.isUploaded) && ua3.m(this.isLocal, contentHints.isLocal) && ua3.m(this.endpointParams, contentHints.endpointParams) && this.wantVideo == contentHints.wantVideo && ua3.m(this.playbackClientOverrideId, contentHints.playbackClientOverrideId) && this.sabrFirst == contentHints.sabrFirst && ua3.m(this.maxVideoHeight, contentHints.maxVideoHeight);
    }

    public final boolean getAllowBoundedRange() {
        return this.allowBoundedRange;
    }

    public final boolean getAllowHls() {
        return this.allowHls;
    }

    public final boolean getAllowSabr() {
        return this.allowSabr;
    }

    public final String getEndpointParams() {
        return this.endpointParams;
    }

    public final Integer getMaxVideoHeight() {
        return this.maxVideoHeight;
    }

    public final String getPlaybackClientOverrideId() {
        return this.playbackClientOverrideId;
    }

    public final boolean getSabrFirst() {
        return this.sabrFirst;
    }

    public final boolean getWantVideo() {
        return this.wantVideo;
    }

    public int hashCode() {
        Boolean bool = this.isExplicit;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isKidsContent;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isAgeRestricted;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isLive;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isUploaded;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isLocal;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str = this.endpointParams;
        int iE = gn4.e((iHashCode6 + (str == null ? 0 : str.hashCode())) * 31, 31, this.wantVideo);
        String str2 = this.playbackClientOverrideId;
        int iE2 = gn4.e((iE + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.sabrFirst);
        Integer num = this.maxVideoHeight;
        return iE2 + (num != null ? num.hashCode() : 0);
    }

    public final Boolean isAgeRestricted() {
        return this.isAgeRestricted;
    }

    public final Boolean isExplicit() {
        return this.isExplicit;
    }

    public final Boolean isKidsContent() {
        return this.isKidsContent;
    }

    public final Boolean isLive() {
        return this.isLive;
    }

    public final Boolean isLocal() {
        return this.isLocal;
    }

    public final Boolean isUploaded() {
        return this.isUploaded;
    }

    public String toString() {
        return ExtractionModelsKt.diagnosticSummary(this);
    }

    public final ContentHints withStreamCapabilities(boolean z, boolean z2, boolean z3) {
        ContentHints contentHintsCopy$default = copy$default(this, null, null, null, null, null, null, null, false, null, false, null, 2047, null);
        contentHintsCopy$default.allowHls = z;
        contentHintsCopy$default.allowSabr = z2;
        contentHintsCopy$default.allowBoundedRange = z3;
        return contentHintsCopy$default;
    }

    public ContentHints(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, boolean z, String str2, boolean z2, Integer num) {
        this.isExplicit = bool;
        this.isKidsContent = bool2;
        this.isAgeRestricted = bool3;
        this.isLive = bool4;
        this.isUploaded = bool5;
        this.isLocal = bool6;
        this.endpointParams = str;
        this.wantVideo = z;
        this.playbackClientOverrideId = str2;
        this.sabrFirst = z2;
        this.maxVideoHeight = num;
        this.allowHls = true;
        this.allowSabr = true;
        this.allowBoundedRange = true;
    }

    public ContentHints() {
        this(null, null, null, null, null, null, null, false, null, false, null, 2047, null);
    }
}
